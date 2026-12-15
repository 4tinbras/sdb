package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Getter
public class KeyValueTable<K extends Comparable<? super K>, V> {

    private SkipList<K, V> cacheTable;
    private Path mainFilePath;
    private AppendOnlyLog<K, V> appendOnlyLog;
    private Class<K> keyClass;
    private Class<V> valueClass;

    public DataRecord getRecord(final K comparisonKey) throws IOException {
        SkipListNode<K, V> value = cacheTable.search(comparisonKey);
        if (value != null) {
            return new DataRecord(value.key, value.value, value.insertionTimestamp);
        } else {
            List<LogEntry<K, V>> entries = appendOnlyLog.readAllEntries();
            Optional<LogEntry<K, V>> entry = entries.stream().filter(item -> item.getKey().equals(comparisonKey)).findFirst();

            if (entry.isPresent()) {
                return new DataRecord((K) entry.get().getKey(), (V) entry.get().getValue(), 0L);
            }
        }

        return null;
    }

    public DataRecord saveRecord(final K key, final V value) throws IOException {
        final long epochTimestamp = System.currentTimeMillis();

        cacheTable.insert(key, value, epochTimestamp);

        appendOnlyLog.writeToBuffer(new LogEntry<>(key, value));

        return new DataRecord(key, value, epochTimestamp);
    }


    @Getter
    @AllArgsConstructor
    public class DataRecord {
        private K key;
        private V value;
        private long timestamp;
    }
}
