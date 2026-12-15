package org.example.structures;


import lombok.Getter;

@Getter
public class SkipListNode<K extends Comparable<? super K>, V> {
    private final K key;
    private final V value;
    SkipListNode<K, V>[] forward;
    private final long insertionTimestamp;

    public SkipListNode(K key, V value, int level, long insertionTimestamp) {
        this.key = key;
        this.value = value;
        this.forward = new SkipListNode[level + 1];
        this.insertionTimestamp = insertionTimestamp;
    }
}