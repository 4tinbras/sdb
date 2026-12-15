package org.example.structures;

import tools.jackson.databind.ObjectMapper;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class AppendOnlyLog<K, V> implements AutoCloseable {

    private final static String CURRENT_FILE= "current_wal";
    private final static String ARCHIVED_FILE_PREFIX= "db_wal_";

    private final int maxFileSize; //8192 <- max size of underlying buffer
    private final Path path;
    private File file;
    private FileWriter fileWriter;
    private BufferedWriter bufferedWriter;
    private final ObjectMapper objectMapper;

    public AppendOnlyLog(Path path, ObjectMapper objectMapper, int maxFileSize
    ) throws IOException {
        this.path = path;
        this.file = new File(path.toString(), CURRENT_FILE);
        this.fileWriter = new FileWriter(file, true);
        this.bufferedWriter = new BufferedWriter(fileWriter, 64);
        this.objectMapper = objectMapper;
        this.maxFileSize = maxFileSize;
    }

    public void writeToBuffer(final LogEntry<K, V> content) throws IOException {
        writeToBuffer(content, String.valueOf(Instant.now().toEpochMilli()));
    }

    public void writeToBuffer(final LogEntry<K, V> content, String timeSuffix) throws IOException {
        if (file.length() > maxFileSize) {
            //if greater than log threshold - close the file, rename it and open new file
            File renamed = new File(path.toString(), ARCHIVED_FILE_PREFIX + timeSuffix);
            boolean succeeded = file.renameTo(renamed);

            //reinitialize all fields to create new current wal
            this.file = new File(path.toString(), CURRENT_FILE);
            this.fileWriter = new FileWriter(file, true);
            this.bufferedWriter = new BufferedWriter(fileWriter, 32);

            bufferedWriter.write(serialize(content));
            bufferedWriter.flush();
        } else {
            bufferedWriter.newLine();
            bufferedWriter.write(serialize(content));
            bufferedWriter.flush();
        }
    }

    //TODO: needs similar method for reading all WALs in the directory
    public List<LogEntry<K, V>> readAllEntries() throws IOException {
        List<LogEntry<K, V>> entries = new ArrayList<>();
        for (String line : Files.readAllLines(Path.of(path.toString(), CURRENT_FILE))) {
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
