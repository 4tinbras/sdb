package org.example;

import org.example.model.*;

import java.time.Instant;
import java.util.Scanner;

public class Main {
    static void main() {

        IO.println(String.format("Hello and welcome!"));
        Scanner scanner = new Scanner(System.in);
        scanner.useDelimiter(";");

        SqlCommandParser parser = new SqlCommandParser();

        VirtualMachine vm = new VirtualMachine();

        SkipList<Integer, Integer> skipList = new SkipList<>(new SkipListNode<Integer, Integer>(11, 11, 4, Instant.now().toEpochMilli()), 4);

        while (true) {
            IO.println(String.format("Please insert your command or use ctrl+d to terminate."));
            String userResponse = scanner.next();

            SqlCommand command = parser.parseSqlCommand(userResponse);

            KeyValueTable<Integer, String>.DataRecord outcome = vm.execute(command);

            IO.println(outcome.toString());
        }
    }
}
