package org.example.structures;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class LogEntry<K, V> {
    private K key;
    private V value;
    private long insertionTimestamp;
}
