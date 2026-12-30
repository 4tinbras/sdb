package org.example.model.parsing;

import org.example.model.SqlCommand;
import org.example.parsing.SqlCommandParser;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.ObjectMapper;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SqlCommandParserTest {

    //_______________________________SELECT_TESTS_______________________________//
    @Test
    void givenValidSelectStmt_whenParse_thenCorrect() {
        String validSqlSelectStmt = "SELECT id FROM user";
        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand outcome = parser.parseSqlCommand(validSqlSelectStmt);

        assertEquals(SqlCommand.CommandType.SELECT, outcome.getCommandType());
        assertEquals("id", outcome.getCommandTargetOperands().getFirst());
        assertEquals("user", outcome.getTableName());
    }

    @Test
    void givenValidSelectStmtWIthKeyClause_whenParse_thenCorrect() {
        String validSqlSelectStmt = "SELECT id FROM user WHERE _ID = 11";
        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand<String, String> outcome = parser.parseSqlCommand(validSqlSelectStmt);

        assertEquals(SqlCommand.CommandType.SELECT, outcome.getCommandType());
        assertEquals("id", outcome.getCommandTargetOperands().getFirst());
        assertEquals("user", outcome.getTableName());

        String outcomeId = outcome.getKeyPredicates().get("_ID");
        assertEquals("11", outcomeId);
    }

    @Test
    void givenMultipleColsInSelectStmt_whenParse_thenCorrect() {
        String validSqlSelectStmt = "SELECT id, name, surname FROM user";
        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand outcome = parser.parseSqlCommand(validSqlSelectStmt);

        assertEquals(SqlCommand.CommandType.SELECT, outcome.getCommandType());
        assertEquals("id", outcome.getCommandTargetOperands().getFirst());
        assertEquals("name", outcome.getCommandTargetOperands().get(1));
        assertEquals("surname", outcome.getCommandTargetOperands().getLast());
        assertEquals("user", outcome.getTableName());
    }

    @Test
    void givenInvalidSelectStmt_whenParse_thenThrowException() {
        String invalidSelectStmt = "SELECT FROM user";

        SqlCommandParser parser = new SqlCommandParser();

        assertThrows(RuntimeException.class, () -> parser.parseSqlCommand(invalidSelectStmt));
    }

    //_______________________________INSERT_TESTS_______________________________//

    @Test
    void givenValidInsertStmt_whenParse_thenCorrect() {
        String validSqlInsertStmt = "INSERT INTO table (column) VALUES (value)";
        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand outcome = parser.parseSqlCommand(validSqlInsertStmt);

        assertEquals(SqlCommand.CommandType.INSERT_INTO, outcome.getCommandType());
        assertEquals("column", outcome.getCommandTargetOperands().getFirst());
        assertEquals("value", outcome.getCommandValueOperands().getFirst());
        assertEquals("table", outcome.getTableName());
    }

    @Test
    void givenValidInsertStmtToKeyValueTable_whenParse_thenCorrect() {
        String validSqlInsertStmt = "INSERT INTO table (_ID, _VALUE) VALUES (13, 'lucky')";
        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand outcome = parser.parseSqlCommand(validSqlInsertStmt);

        assertEquals(SqlCommand.CommandType.INSERT_INTO, outcome.getCommandType());
        assertEquals("13", outcome.getKeyPredicates().get("_ID"));
        assertEquals("lucky", outcome.getValuePredicates().get("_VALUE"));
        assertEquals("table", outcome.getTableName());
    }

    @Test
    void givenCommand_whenParseValues_thenValuesMappedToCorrectTypes() {
        ObjectMapper objectMapper = new ObjectMapper();
        Clock clock = Clock.fixed(Instant.ofEpochMilli(110L), ZoneId.systemDefault());

        SqlCommand<String, String> initialCommand = new SqlCommand<>(SqlCommand.CommandType.INSERT_INTO, "table",
                null, null,
                Map.of("_ID", "34"), Map.of("_VALUE", "lucky"));

        SqlCommand<String, String> initialCommand2 = new SqlCommand<>(SqlCommand.CommandType.INSERT_INTO, "table",
                null, null,
                Map.of("_ID", objectMapper.writeValueAsString(ZonedDateTime.now(clock))), Map.of("_VALUE", "lucky"));

        SqlCommandParser parser = new SqlCommandParser();
        SqlCommand<Integer, String> outcome = parser.parseArguments(initialCommand, Integer.class, String.class);
        SqlCommand<ZonedDateTime, String> outcome2 = parser.parseArguments(initialCommand2, ZonedDateTime.class, String.class);

        assertEquals(34, outcome.getKeyPredicates().get("_ID"));
        assertEquals("lucky", outcome.getValuePredicates().get("_VALUE"));

        assertEquals(ZonedDateTime.parse("1970-01-01T00:00:00.110Z"), outcome2.getKeyPredicates().get("_ID"));
        assertEquals("lucky", outcome2.getValuePredicates().get("_VALUE"));
    }

    @Test
    void givenInvalidInsertStmt_whenParse_thenThrowException() {
        String validSqlInsertStmt = "INSERT table VALUES (value)";
        SqlCommandParser parser = new SqlCommandParser();

        assertThrows(RuntimeException.class, () -> parser.parseSqlCommand(validSqlInsertStmt));
    }

    //_______________________________DELETE_TESTS_______________________________//

    @Test
    void givenValidDeleteStmt_whenParse_thenCorrect() {
        String validSqlDeleteStmt = "DELETE FROM table WHERE _ID = 13";
        SqlCommandParser parser = new SqlCommandParser();

        SqlCommand initialCommand = parser.parseSqlCommand(validSqlDeleteStmt);

        assertEquals(SqlCommand.CommandType.DELETE, initialCommand.getCommandType());
        assertEquals("13", initialCommand.getKeyPredicates().get("_ID"));

        SqlCommand<Integer, String> command = parser.parseArguments(initialCommand, Integer.class, String.class);
        assertEquals(13, command.getKeyPredicates().get("_ID"));
    }
}