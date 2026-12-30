// Generated from Sqlcommand.g4 by ANTLR 4.13.2

package org.example.antlr;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link SqlcommandParser}.
 */
public interface SqlcommandListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#sqlstmt}.
	 * @param ctx the parse tree
	 */
	void enterSqlstmt(SqlcommandParser.SqlstmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#sqlstmt}.
	 * @param ctx the parse tree
	 */
	void exitSqlstmt(SqlcommandParser.SqlstmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#deletestmt}.
	 * @param ctx the parse tree
	 */
	void enterDeletestmt(SqlcommandParser.DeletestmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#deletestmt}.
	 * @param ctx the parse tree
	 */
	void exitDeletestmt(SqlcommandParser.DeletestmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#selectstmt}.
	 * @param ctx the parse tree
	 */
	void enterSelectstmt(SqlcommandParser.SelectstmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#selectstmt}.
	 * @param ctx the parse tree
	 */
	void exitSelectstmt(SqlcommandParser.SelectstmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#insertstmt}.
	 * @param ctx the parse tree
	 */
	void enterInsertstmt(SqlcommandParser.InsertstmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#insertstmt}.
	 * @param ctx the parse tree
	 */
	void exitInsertstmt(SqlcommandParser.InsertstmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#insertkeyvaluestmt}.
	 * @param ctx the parse tree
	 */
	void enterInsertkeyvaluestmt(SqlcommandParser.InsertkeyvaluestmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#insertkeyvaluestmt}.
	 * @param ctx the parse tree
	 */
	void exitInsertkeyvaluestmt(SqlcommandParser.InsertkeyvaluestmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#selector}.
	 * @param ctx the parse tree
	 */
	void enterSelector(SqlcommandParser.SelectorContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#selector}.
	 * @param ctx the parse tree
	 */
	void exitSelector(SqlcommandParser.SelectorContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#where_generic_clause}.
	 * @param ctx the parse tree
	 */
	void enterWhere_generic_clause(SqlcommandParser.Where_generic_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#where_generic_clause}.
	 * @param ctx the parse tree
	 */
	void exitWhere_generic_clause(SqlcommandParser.Where_generic_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#where_id_clause}.
	 * @param ctx the parse tree
	 */
	void enterWhere_id_clause(SqlcommandParser.Where_id_clauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#where_id_clause}.
	 * @param ctx the parse tree
	 */
	void exitWhere_id_clause(SqlcommandParser.Where_id_clauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#value}.
	 * @param ctx the parse tree
	 */
	void enterValue(SqlcommandParser.ValueContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#value}.
	 * @param ctx the parse tree
	 */
	void exitValue(SqlcommandParser.ValueContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#stringliteral}.
	 * @param ctx the parse tree
	 */
	void enterStringliteral(SqlcommandParser.StringliteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#stringliteral}.
	 * @param ctx the parse tree
	 */
	void exitStringliteral(SqlcommandParser.StringliteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link SqlcommandParser#alphanumeric}.
	 * @param ctx the parse tree
	 */
	void enterAlphanumeric(SqlcommandParser.AlphanumericContext ctx);
	/**
	 * Exit a parse tree produced by {@link SqlcommandParser#alphanumeric}.
	 * @param ctx the parse tree
	 */
	void exitAlphanumeric(SqlcommandParser.AlphanumericContext ctx);
}