package org.example.model;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;

@RequiredArgsConstructor
public class VirtualMachine<K extends Comparable<? super K>, V> {

    private final HashMap<String, KeyValueTable<K, V>> tables;
    private final ObjectMapper mapper;

    public KeyValueTable<K, V>.DataRecord execute(final SqlCommand<K, V> command) throws IOException {

        KeyValueTable<K, V> table = tables.get(command.getTableName());

        if (table == null) {
            throw new RuntimeException("Table " + command.getTableName() + " not found");
        }

        switch (command.getCommandType()) {
            case SELECT -> {
                return table.getRecord((K) command.getKeyPredicates().get("_ID"));
            }

            case INSERT_INTO -> {
                K key = (K) command.getKeyPredicates().get("_ID");

                return table.saveRecord(key, (V) command.getValuePredicates().get("_VALUE"));
            }

            default -> {
                throw new RuntimeException("Unknown command type: " + command.getCommandType());
            }
        }
    }
}
