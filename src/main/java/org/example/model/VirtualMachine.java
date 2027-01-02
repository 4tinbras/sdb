package org.example.model;

import lombok.RequiredArgsConstructor;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;

@RequiredArgsConstructor
public class VirtualMachine {

    private final HashMap<String, KeyValueTable<? extends Comparable<?>, ?>> tables;
    private final ObjectMapper mapper;

    public <K extends Comparable<? super K>, V> KeyValueTable<K, V>.DataRecord execute(final SqlCommand<K, V> command) throws IOException {

        KeyValueTable<K, V> table = (KeyValueTable<K, V>) tables.get(command.getTableName());

        if (table == null) {
            throw new RuntimeException("Table " + command.getTableName() + " not found");
        }

        switch (command.getCommandType()) {
            case SELECT -> {
                return table.getRecord(command.getKeyPredicates().get("_ID"));
            }

            case INSERT_INTO -> {

                var key = command.getKeyPredicates().get("_ID");

                return table.saveRecord(key, command.getValuePredicates().get("_VALUE"));
            }

            case DELETE -> {
                var key = command.getKeyPredicates().get("_ID");
                boolean val = table.deleteRecord(key);
                return null;
            }

            default -> {
                throw new RuntimeException("Unknown command type: " + command.getCommandType());
            }
        }
    }
}
