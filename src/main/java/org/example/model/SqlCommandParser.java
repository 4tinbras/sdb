package org.example.model;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ErrorNodeImpl;
import org.antlr.v4.runtime.tree.ParseTree;
import org.example.antlr.SqlcommandBaseListener;
import org.example.antlr.SqlcommandLexer;
import org.example.antlr.SqlcommandParser;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SqlCommandParser extends SqlcommandBaseListener {

    public SqlCommandParser() {
    }

    public SqlCommand parseSqlCommand(String input) throws RuntimeException {
        try {
            //TODO: sanitize values
            IO.println("SqlCommandParser: Parsing the sql command string.");

            SqlcommandLexer lexer = new SqlcommandLexer(CharStreams.fromString(input));
            SqlcommandParser parser = new SqlcommandParser(new CommonTokenStream(lexer));
            SqlcommandParser.SqlstmtContext sqlstmtContext = parser.sqlstmt();

            if (parser.getContext() != null) {
                throw new RuntimeException("Invalid sql command string.");
            }

            return switch (sqlstmtContext.children.getFirst()) {
                case SqlcommandParser.InsertkeyvaluestmtContext insertkeyvaluestmtContext -> {

                    if (insertkeyvaluestmtContext.children.stream().anyMatch(child -> child instanceof ErrorNodeImpl)) {
                        throw new RuntimeException("Invalid sql command string.");
                    }

                    yield parseInsertKeyValueStatement(insertkeyvaluestmtContext);
                }
                case SqlcommandParser.SelectstmtContext selectstmtCtx -> {

                    if (selectstmtCtx.children.stream().anyMatch(child -> child instanceof ErrorNodeImpl)) {
                        throw new RuntimeException("Invalid sql command string.");
                    }

                    yield parseSelectStatement(selectstmtCtx);
                }
                case SqlcommandParser.InsertstmtContext insertstmtCtx -> {

                    if (insertstmtCtx.children.stream().anyMatch(child -> child instanceof ErrorNodeImpl)) {
                        throw new RuntimeException("Invalid sql command string.");
                    }

                    yield parseInsertStatement(insertstmtCtx);
                }
                default -> throw new RuntimeException("Invalid sql command string.");
            };

        } catch (Exception ex) {
            throw new RuntimeException("Error parsing SQL command", ex);
        }
    }

    private SqlCommand<Integer, String> parseSelectStatement(SqlcommandParser.SelectstmtContext ctx) {
        List<String> columnSelectors = ctx.selector().children.stream()
                .filter(item -> !item.getText().equals(","))
                .map(ParseTree::getText)
                .toList();

        Optional<ParseTree> indexOfFrom = ctx.children.stream().filter(item -> item.getText().equals("FROM")).findFirst();
        Optional<ParseTree> indexOfWhere = ctx.children.stream().filter(item -> item.getText().equals("WHERE")).findFirst();

        String tableName = ctx.children.get(ctx.children.indexOf(indexOfFrom.get()) + 1).getText();

        if (indexOfWhere.isPresent()) {
            //if table is key-value - take specialized where first
            String objectId = ctx.where_id_clause().getChild(2).getText();

            SqlCommand<Integer, String> newCommand = new SqlCommand<>(
                    SqlCommand.CommandType.SELECT, tableName,
                    columnSelectors, null, Map.of("_ID", Integer.parseInt(objectId)), null);

            return newCommand;
        }

        SqlCommand<Integer, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.SELECT, tableName,
                columnSelectors, null, null, null);

        return newCommand;
    }

    private SqlCommand<Integer, String> parseInsertStatement(SqlcommandParser.InsertstmtContext ctx) {
        List<String> columnSelectors = ctx.children.stream()
                .filter(item -> !item.getText().equals("(") && !item.getText().equals(")"))
                .map(ParseTree::getText)
                .toList();

        List<String> columns = columnSelectors.subList(3, columnSelectors.indexOf("VALUES"));
        List<String> values = columnSelectors.subList(columnSelectors.indexOf("VALUES") + 1, columnSelectors.size());

        SqlCommand<Integer, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.INSERT_INTO, ctx.getChild(2).getText(),
                columns, values, null, null);

        return newCommand;
    }

    private SqlCommand<Integer, String> parseInsertKeyValueStatement(SqlcommandParser.InsertkeyvaluestmtContext ctx) {
        List<String> columnSelectors = ctx.children.stream()
                .filter(item -> !item.getText().equals("(") && !item.getText().equals(")") && !item.getText().equals(","))
                .map(ParseTree::getText)
                .toList();

        List<String> columns = columnSelectors.subList(3, columnSelectors.indexOf("VALUES"));
        List<String> values = columnSelectors.subList(columnSelectors.indexOf("VALUES") + 1, columnSelectors.size());

        SqlCommand<Integer, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.INSERT_INTO, ctx.getChild(2).getText(),
                columns, values,
                Map.of(columns.getFirst(), Integer.parseInt(values.getFirst())),
                Map.of(columns.getLast(), values.getLast().replaceAll("'", "")));

        return newCommand;
    }
}
