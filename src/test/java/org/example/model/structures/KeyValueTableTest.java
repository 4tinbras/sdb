package org.example.model.structures;

import org.example.model.KeyValueTable;
import org.example.structures.AppendOnlyLog;
import org.example.structures.LogEntry;
import org.example.structures.SkipList;
import org.example.structures.SkipListNode;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;

class KeyValueTableTest {


    @Test
    void givenRecordIsInMemTable_whenGetRecord_returnRecordFromMemTable() throws IOException {
        SkipList<Integer, String> skipList = Mockito.mock(SkipList.class);
        SkipListNode<Integer, String> result = new SkipListNode<>(11, "bananas", 0, 10101L);
        Mockito.when(skipList.search(eq(11))).thenReturn(result);

        KeyValueTable<Integer, String> subject = new KeyValueTable<>(skipList, null, null, Integer.class, String.class);

        assertEquals(result.getKey(), subject.getRecord(11).getKey());
        assertEquals(result.getValue(), subject.getRecord(11).getValue());
        assertEquals(result.getInsertionTimestamp(), subject.getRecord(11).getTimestamp());
    }

    @Test
    void givenRecordIsNotInMemTableAndIsPresentInWal_whenGetRecord_returnRecordFromWAL() throws IOException {
        SkipList<Integer, String> skipList = Mockito.mock(SkipList.class);
        Mockito.when(skipList.search(eq(11))).thenReturn(null);

        LogEntry<Integer, String> result = new LogEntry(11, Optional.of("unlucky"), System.currentTimeMillis());
        AppendOnlyLog<Integer, String> wal = Mockito.mock(AppendOnlyLog.class);
        Mockito.when(wal.readAllEntries()).thenReturn(List.of(result));

        KeyValueTable<Integer, String> subject = new KeyValueTable<>(skipList, null, wal, Integer.class, String.class);

        assertEquals(result.getKey(), subject.getRecord(11).getKey());
        assertEquals(result.getValue(), subject.getRecord(11).getValue());
    }

    @Test
    void givenRecordIsNotInMemTableAndNotInWal_whenGetRecord_returnNull() throws IOException {
        SkipList<Integer, String> skipList = Mockito.mock(SkipList.class);
        Mockito.when(skipList.search(eq(11))).thenReturn(null);

        AppendOnlyLog<Integer, String> wal = Mockito.mock(AppendOnlyLog.class);
        Mockito.when(wal.readAllEntries()).thenReturn(List.of());

        KeyValueTable<Integer, String> subject = new KeyValueTable<Integer, String>(skipList, null, wal, Integer.class, String.class);

        assertEquals(null, subject.getRecord(11));
    }

    @Test
    void givenRecordSaved_whenSaveRecord_thenSavedAndReturnRecord() throws IOException {
        SkipList<Integer, String> skipList = Mockito.mock(SkipList.class);

        AppendOnlyLog<Integer, String> wal = Mockito.mock(AppendOnlyLog.class);

        KeyValueTable<Integer, String> subject = new KeyValueTable<Integer, String>(skipList, null, wal, Integer.class, String.class);
        KeyValueTable.DataRecord result = subject.saveRecord(11, "value");
        assertEquals(11, result.getKey());
        assertEquals("value", result.getValue());
    }

}