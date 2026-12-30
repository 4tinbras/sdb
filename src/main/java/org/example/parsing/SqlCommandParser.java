package org.example.parsing;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ErrorNodeImpl;
import org.antlr.v4.runtime.tree.ParseTree;
import org.example.antlr.SqlcommandBaseListener;
import org.example.antlr.SqlcommandLexer;
import org.example.antlr.SqlcommandParser;
import org.example.model.SqlCommand;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class SqlCommandParser extends SqlcommandBaseListener {

    ObjectMapper objectMapper;


    public SqlCommandParser() {
        this.objectMapper = new ObjectMapper();

    }

    public SqlCommand<String, String> parseSqlCommand(String input) throws RuntimeException {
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
                case SqlcommandParser.DeletestmtContext deletestmtCtx -> {
                    if (deletestmtCtx.children.stream().anyMatch(child -> child instanceof ErrorNodeImpl)) {
                        throw new RuntimeException("Invalid sql command string.");
                    }

                    yield parseDeleteStatement(deletestmtCtx);
                }
                default -> throw new RuntimeException("Invalid sql command string.");
            };

        } catch (Exception ex) {
            throw new RuntimeException("Error parsing SQL command", ex);
        }
    }

    public <K extends Comparable<? super K>, V> SqlCommand<K,V> parseArguments (SqlCommand<String, String> commandToParse, Class<? extends Comparable<?>> keyType, Class<?> valueType) {

        JavaType keyJavaType = objectMapper.getTypeFactory().constructType(keyType);
        JavaType valueJavaType = objectMapper.getTypeFactory().constructType(valueType);

        K key = keyType.equals(String.class) ? (K) commandToParse.getKeyPredicates().get("_ID") : objectMapper.readValue(commandToParse.getKeyPredicates().get("_ID"), keyJavaType);

        if (SqlCommand.CommandType.INSERT_INTO.equals(commandToParse.getCommandType())) {
            // object mapper works out of the box for numeric strings as well as complex types;
            // there probably are edge cases around precision etc. but are knowingly ignored

            V value = valueType.equals(String.class) ? (V) commandToParse.getValuePredicates().get("_VALUE") : objectMapper.readValue(commandToParse.getValuePredicates().get("_VALUE"), valueJavaType);

            return new SqlCommand<K, V>(commandToParse.getCommandType(), commandToParse.getTableName(),
                    commandToParse.getCommandTargetOperands(), commandToParse.getCommandValueOperands(),
                    Map.of("_ID", key), Map.of("_VALUE", value));
        } else {

            return new SqlCommand<K, V>(commandToParse.getCommandType(), commandToParse.getTableName(),
                    commandToParse.getCommandTargetOperands(), commandToParse.getCommandValueOperands(),
                    Map.of("_ID", key), null);
        }
    }

    private SqlCommand<String, String> parseSelectStatement(SqlcommandParser.SelectstmtContext ctx) {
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

            SqlCommand<String, String> newCommand = new SqlCommand<>(
                    SqlCommand.CommandType.SELECT, tableName,
                    columnSelectors, null, Map.of("_ID", objectId), null);

            return newCommand;
        }

        SqlCommand<String, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.SELECT, tableName,
                columnSelectors, null, null, null);

        return newCommand;
    }

    private SqlCommand<String, String> parseInsertStatement(SqlcommandParser.InsertstmtContext ctx) {
        List<String> columnSelectors = ctx.children.stream()
                .filter(item -> !item.getText().equals("(") && !item.getText().equals(")"))
                .map(ParseTree::getText)
                .toList();

        List<String> columns = columnSelectors.subList(3, columnSelectors.indexOf("VALUES"));
        List<String> values = columnSelectors.subList(columnSelectors.indexOf("VALUES") + 1, columnSelectors.size());

        SqlCommand<String, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.INSERT_INTO, ctx.getChild(2).getText(),
                columns, values, null, null);

        return newCommand;
    }

    private SqlCommand<String, String> parseInsertKeyValueStatement(SqlcommandParser.InsertkeyvaluestmtContext ctx) {
        List<String> columnSelectors = ctx.children.stream()
                .filter(item -> !item.getText().equals("(") && !item.getText().equals(")") && !item.getText().equals(","))
                .map(ParseTree::getText)
                .toList();

        List<String> columns = columnSelectors.subList(3, columnSelectors.indexOf("VALUES"));
        List<String> values = columnSelectors.subList(columnSelectors.indexOf("VALUES") + 1, columnSelectors.size());

        SqlCommand<String, String> newCommand = new SqlCommand<>(
                SqlCommand.CommandType.INSERT_INTO, ctx.getChild(2).getText(),
                columns, values,
                Map.of(columns.getFirst(), values.getFirst()),
                Map.of(columns.getLast(), values.getLast().replaceAll("'", "")));

        return newCommand;
    }

    public SqlCommand<String, String> parseDeleteStatement(SqlcommandParser.DeletestmtContext ctx) {

        String tableName = ctx.children.get(2).getText();

        Optional<ParseTree> indexOfWhere = ctx.children.stream().filter(item -> item.getText().equals("WHERE")).findFirst();

        if (indexOfWhere.isPresent()) {
            //if table is key-value - take specialized where first
            String objectId = ctx.where_id_clause().getChild(2).getText();

            SqlCommand<String, String> newCommand = new SqlCommand<>(
                    SqlCommand.CommandType.DELETE, tableName,
                    null, null, Map.of("_ID", objectId), null);

            return newCommand;
        }

        throw new UnsupportedOperationException("Delete statement supported only for key-value table");
    }
}
