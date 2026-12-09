package org.example.model;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class VirtualMachineTest {


    @Test
    void givenSelectCommandAndValidTable_whenExecute_thenRunGetOnTheTable() throws IOException {
        KeyValueTable<Integer, String> table = Mockito.mock(KeyValueTable.class);
        KeyValueTable.DataRecord dataRecord = Mockito.mock(KeyValueTable.DataRecord.class);
        Mockito.when(table.getRecord(Mockito.eq(11))).thenReturn(dataRecord);
        HashMap<String, KeyValueTable<Integer, String>> map = new HashMap<>();
        map.put("table", table);

        SqlCommand<Integer, String> command = new SqlCommand<>(SqlCommand.CommandType.SELECT, "table", null, null, Map.of("_ID", 11), null);
        VirtualMachine<Integer, String> virtualMachine = new VirtualMachine<Integer, String>(map, new ObjectMapper());
        assertEquals(dataRecord, virtualMachine.execute(command));
    }

    @Test
    void givenInsertCommandAndValidTable_whenExecute_thenRunGetOnTheTable() throws IOException {
        KeyValueTable<Integer, String> table = Mockito.mock(KeyValueTable.class);
        KeyValueTable.DataRecord dataRecord = Mockito.mock(KeyValueTable.DataRecord.class);
        Mockito.when(table.saveRecord(Mockito.eq(11), Mockito.anyString())).thenReturn(dataRecord);
        HashMap<String, KeyValueTable<Integer, String>> map = new HashMap<>();
        map.put("table", table);

        SqlCommand<Integer, String> command = new SqlCommand<>(SqlCommand.CommandType.INSERT_INTO, "table", null, null, Map.of("_ID", 11), Map.of("_VALUE", "value"));
        VirtualMachine<Integer, String> virtualMachine = new VirtualMachine<Integer, String>(map, new ObjectMapper());
        assertEquals(dataRecord, virtualMachine.execute(command));
    }

    @Test
    void givenUnknownCommand_whenExecute_thenThrowAnException() {
        KeyValueTable<Integer, String> table = Mockito.mock(KeyValueTable.class);
        HashMap<String, KeyValueTable<Integer, String>> map = new HashMap<>();
        map.put("table", table);

        SqlCommand<Integer, String> command = new SqlCommand<>(SqlCommand.CommandType.UPDATE, "unknown", null, null, null, null);
        VirtualMachine<Integer, String> virtualMachine = new VirtualMachine<Integer, String>(map, new ObjectMapper());
        assertThrows(RuntimeException.class, () -> virtualMachine.execute(command));

    }

    @Test
    void givenSelectCommandAndUnknownTable_whenExecute_thenThrowAnException() {
        KeyValueTable<Integer, String> table = Mockito.mock(KeyValueTable.class);
        HashMap<String, KeyValueTable<Integer, String>> map = new HashMap<>();
        map.put("table", table);

        SqlCommand<Integer, String> command = new SqlCommand<>(SqlCommand.CommandType.SELECT, "unknown", null, null, null, null);
        VirtualMachine<Integer, String> virtualMachine = new VirtualMachine<Integer, String>(map, new ObjectMapper());
        assertThrows(RuntimeException.class, () -> virtualMachine.execute(command));
    }
}