package org.example.model;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;

@RequiredArgsConstructor
@AllArgsConstructor
public class VirtualMachine {

    private HashMap<String, KeyValueTable<Integer, String>> tables;

    public KeyValueTable<Integer, String>.DataRecord execute(SqlCommand command) {

        switch (command.getCommandType()) {
            case SELECT -> {
                KeyValueTable<Integer, String> table = tables.get(command.getTableName());

                if (table == null) {
                    throw new RuntimeException("Table " + command.getTableName() + " not found");
                }

                //TODO: Update to account for _ID clause
                return table.getRecord((Integer) command.getKeyPredicates().get("_ID"));
            }
            default -> {
                throw new RuntimeException("Unknown command type: " + command.getCommandType());
            }
        }
    }
}
