package org.example.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
@EqualsAndHashCode
public class SqlCommand <K extends Comparable<? super K>, V> {
    private final CommandType commandType;
    private final String tableName;
    private final List<String> commandTargetOperands;
    private final List<String> commandValueOperands;
    private final Map<String, K> keyPredicates;
    private final Map<String, V> valuePredicates;

    public SqlCommand(CommandType commandType, String tableName,
                      List<String> commandTargetOperands, List<String> commandValueOperands,
                      Map<String, K> keyPredicates,
                      Map<String, V> valuePredicates
    ) {
        this.commandType = commandType;
        this.tableName = tableName;
        this.keyPredicates = keyPredicates;
        this.valuePredicates = valuePredicates;
        this.commandTargetOperands = commandTargetOperands;
        this.commandValueOperands = commandValueOperands;
    }

    public enum CommandType {
        SELECT,
        INSERT_INTO,
        DELETE,
        UPDATE,

    }
}
