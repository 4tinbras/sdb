package org.example.model.structures;

import org.example.structures.AppendOnlyLog;
import org.example.structures.LogEntry;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AppendOnlyLogTest {

    @TempDir
    File anotherTempDir;

    @Test
    void givenFileSizeNotOverflowing_whenWriteToFile_thenWriteToCurrentFile() throws Exception {
        try (AppendOnlyLog<Integer, String> subject = new AppendOnlyLog<>(anotherTempDir.toPath(), new ObjectMapper(), 8192);) {
            subject.writeToBuffer(new LogEntry<>(6, Optional.of("temp"), System.currentTimeMillis()));

            List<LogEntry<Integer, String>> result = subject.readAllEntries();
            LogEntry<Integer,String> insertedEntry =
                    result.stream().filter(item -> item.getKey().equals(6)).findFirst().get();
            assertEquals("temp", insertedEntry.getValue().get());
        }
    }

    @Test
    void givenFileSizeOverflowing_whenWriteToFile_thenArchiveOldFileAndWriteToNewFile() throws Exception {
        Clock clock = Clock.fixed(Instant.ofEpochMilli(110L), ZoneId.systemDefault());
        int maxFileSize = 160;

        try (AppendOnlyLog<Integer, String> subject = new AppendOnlyLog<>(anotherTempDir.toPath(), new ObjectMapper(), maxFileSize);) {
            subject.writeToBuffer(
                    new LogEntry<>(6, Optional.of("very_long_string_so_that_it_eventually_got_pass_file_max_size"), Instant.now(clock).toEpochMilli()),
                    String.valueOf(Instant.now(clock).toEpochMilli()));
            subject.writeToBuffer(
                    new LogEntry<>(7, Optional.of("another_rather_lengthy_string_forcing_rolling_update_of_next_string_without_any_further_interaction"), Instant.now(clock).toEpochMilli()),
                    String.valueOf(Instant.now(clock).toEpochMilli()));
            subject.writeToBuffer(
                    new LogEntry<>(9, Optional.of("another_rather_lengthy_string_successfully_forcing_rolling_update_without_any_further_interaction"), Instant.now(clock).toEpochMilli()),
                    String.valueOf(Instant.now(clock).toEpochMilli()));

            List<LogEntry<Integer, String>> result = subject.readAllEntries();
            assertEquals(1, result.size());

            File rolloverFIle = new File(anotherTempDir.toPath().toString(), "db_wal_110");
            assertTrue(rolloverFIle.exists());
            assertTrue(rolloverFIle.length() > maxFileSize);

            //TODO: add check for contents of previous WAL
        }
    }

    @Test
    void givenFilePresent_whenReadAll_thenReadFromFile() throws Exception {
        final Path pathWal = Paths.get("src/test/resources/");

        try (AppendOnlyLog<Integer, String> subject = new AppendOnlyLog<>(pathWal, new ObjectMapper(), 8192);) {
            List<LogEntry<Integer, String>> result = subject.readAllEntries();

            assertEquals(1, result.size());
            assertEquals(13, result.getFirst().getKey());
            assertEquals("lucky", result.getFirst().getValue().get());
        }

    }

}