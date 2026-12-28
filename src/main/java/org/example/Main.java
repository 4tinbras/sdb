package org.example;

import org.example.model.KeyValueTable;
import org.example.model.SqlCommand;
import org.example.model.VirtualMachine;
import org.example.parsing.SqlCommandParser;
import org.example.structures.AppendOnlyLog;
import org.example.structures.SkipList;
import org.example.structures.SkipListNode;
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

        IO.println("Hello and welcome!");


        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter(";");

        SqlCommandParser parser = new SqlCommandParser();

        AppendOnlyLog<Integer, String> wal = new AppendOnlyLog<>(pathWal, new ObjectMapper(), 8192);

        SkipList<Integer, String> skipList = new SkipList<>(new SkipListNode<>(11, "11", 4, Instant.now().toEpochMilli()), 4);
        KeyValueTable<Integer, String> table = new KeyValueTable<>(skipList, pathWal, wal, Integer.class, String.class);
        HashMap<String, KeyValueTable<? extends Comparable<?>, ?>> knownTables = new HashMap<>();
        knownTables.put("users", table);

        VirtualMachine vm = new VirtualMachine(knownTables, new ObjectMapper());

        while (true) {
            IO.println("Please insert your command or use ctrl+d to terminate.");
            String userResponse = scanner.next();

            SqlCommand<String, String> command = parser.parseSqlCommand(userResponse);

            // table types should be propagated via VM
            var fullyParsed = parser.parseArguments(command,
                    knownTables.get(command.getTableName()).getKeyClass(),
                    knownTables.get(command.getTableName()).getValueClass());

            var outcome = vm.execute(fullyParsed);

            if (outcome != null) {
                IO.println(outcome.getKey());
                IO.println(outcome.getValue());
            } else {
                IO.println("Not found");
            }
        }
    }
}
