package org.example;

import org.example.model.*;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.HashMap;
import java.util.Scanner;

public class Main {

    static void main() throws IOException {
        final Path pathWal = Paths.get("src/main/resources/");

        IO.println(String.format("Hello and welcome!"));
        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter(";");

        SqlCommandParser parser = new SqlCommandParser();

        AppendOnlyLog wal = new AppendOnlyLog<>(pathWal, new ObjectMapper(), 8192);

        SkipList<Integer, String> skipList = new SkipList<>(new SkipListNode<>(11, "11", 4, Instant.now().toEpochMilli()), 4);
        KeyValueTable<Integer, String> table = new KeyValueTable<>(skipList, pathWal, wal);
        HashMap<String, KeyValueTable<Integer, String>> knownTables = new HashMap<>();
        knownTables.put("users", table);

        VirtualMachine<Integer, String> vm = new VirtualMachine<Integer, String>(knownTables, new ObjectMapper());

        while (true) {
            IO.println(String.format("Please insert your command or use ctrl+d to terminate."));
            String userResponse = scanner.next();

            SqlCommand command = parser.parseSqlCommand(userResponse);

            KeyValueTable<Integer, String>.DataRecord outcome = vm.execute(command);

            if (outcome != null) {
                IO.println(outcome.getKey());
                IO.println(outcome.getValue());
            } else {
                IO.println("Not found");
            }
        }
    }
}
