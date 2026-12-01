package org.example.model;

import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppendOnlyLogTest {

    @Test
    void givenFilePresent_whenReadAll_thenReadFromFile() throws Exception {
        final Path pathWal = Paths.get("src/main/resources/");

        try(AppendOnlyLog<Integer, String> subject = new AppendOnlyLog<>(pathWal, new ObjectMapper());) {
            List<LogEntry<Integer, String>> result = subject.readAllEntries();

            assertEquals(1, result.size());
            assertEquals(13, result.getFirst().getKey());
            assertEquals("lucky", result.getFirst().getValue());
        }

    }

}