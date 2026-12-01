package org.example.model;

import tools.jackson.databind.ObjectMapper;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class AppendOnlyLog<K, V> implements AutoCloseable {

    private final static String CURRENT_FILE= "current_wal";

    private Path path;
    private File file;
    private FileWriter fileWriter;
    private BufferedWriter bufferedWriter;
    private ObjectMapper objectMapper;

    public AppendOnlyLog(Path path, ObjectMapper objectMapper
    ) throws IOException {
        this.path = path;
        this.file = new File(path.toString() + "/" + CURRENT_FILE);
        this.fileWriter = new FileWriter(file, true);
        this.bufferedWriter = new BufferedWriter(fileWriter, 128);
        this.objectMapper = objectMapper;
    }

    public List<LogEntry<K, V>> readAllEntries() throws IOException {
        List<LogEntry<K, V>> entries = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of(path.toString() + "/" + CURRENT_FILE))) {
            if (!line.trim().isEmpty()) {
                entries.add(deserialize(line));
            }
        }
        return entries;
    }

    public String serialize(final LogEntry<K, V> entry) throws IOException {
        String result = objectMapper.writeValueAsString(entry);
        return result;
    }

    public LogEntry<K, V> deserialize(final String entry) throws IOException {
        LogEntry<K, V> result = objectMapper.readValue(entry, LogEntry.class);
        return result;
    }

    @Override
    public void close() throws Exception {
        bufferedWriter.close();
        fileWriter.close();
    }
}
