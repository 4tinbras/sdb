package org.example.structures;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LogEntry<K, V> {
    private K key;
    private Optional<V> value;
    private long insertionTimestamp;
}
