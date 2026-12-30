// Generated from Sqlcommand.g4 by ANTLR 4.13.2

package org.example.antlr;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.ParserATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.tree.ParseTreeListener;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.List;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SqlcommandParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, LIST_SEP=3, SELECT_ALL=4, EQUALS_SIGN=5, SELECT=6, FROM=7, 
		INSERT=8, INTO=9, DELETE=10, VALUES=11, WHERE=12, KEY_ID=13, VALUE_ID=14, 
		SINGLE_QUOTE=15, WORD=16, NUMBER=17, TABULATOR=18, WHITESPACE=19, NEWLINE=20;
	public static final int
		RULE_sqlstmt = 0, RULE_deletestmt = 1, RULE_selectstmt = 2, RULE_insertstmt = 3, 
		RULE_insertkeyvaluestmt = 4, RULE_selector = 5, RULE_where_generic_clause = 6, 
		RULE_where_id_clause = 7, RULE_value = 8, RULE_stringliteral = 9, RULE_alphanumeric = 10;
	private static String[] makeRuleNames() {
		return new String[] {
			"sqlstmt", "deletestmt", "selectstmt", "insertstmt", "insertkeyvaluestmt", 
			"selector", "where_generic_clause", "where_id_clause", "value", "stringliteral", 
			"alphanumeric"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", null, null, null, "'SELECT'", "'FROM'", "'INSERT'", 
			"'INTO'", "'DELETE'", "'VALUES'", "'WHERE'", "'_ID'", "'_VALUE'", "'''", 
			null, null, null, "' '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, "LIST_SEP", "SELECT_ALL", "EQUALS_SIGN", "SELECT", 
			"FROM", "INSERT", "INTO", "DELETE", "VALUES", "WHERE", "KEY_ID", "VALUE_ID", 
			"SINGLE_QUOTE", "WORD", "NUMBER", "TABULATOR", "WHITESPACE", "NEWLINE"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "Sqlcommand.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SqlcommandParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SqlstmtContext extends ParserRuleContext {
		public SelectstmtContext selectstmt() {
			return getRuleContext(SelectstmtContext.class,0);
		}
		public InsertstmtContext insertstmt() {
			return getRuleContext(InsertstmtContext.class,0);
		}
		public InsertkeyvaluestmtContext insertkeyvaluestmt() {
			return getRuleContext(InsertkeyvaluestmtContext.class,0);
		}
		public DeletestmtContext deletestmt() {
			return getRuleContext(DeletestmtContext.class,0);
		}
		public SqlstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_sqlstmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterSqlstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitSqlstmt(this);
		}
	}

	public final SqlstmtContext sqlstmt() throws RecognitionException {
		SqlstmtContext _localctx = new SqlstmtContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_sqlstmt);
		try {
			setState(26);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(22);
				selectstmt();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(23);
				insertstmt();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(24);
				insertkeyvaluestmt();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(25);
				deletestmt();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeletestmtContext extends ParserRuleContext {
		public TerminalNode DELETE() { return getToken(SqlcommandParser.DELETE, 0); }
		public TerminalNode FROM() { return getToken(SqlcommandParser.FROM, 0); }
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode WHERE() { return getToken(SqlcommandParser.WHERE, 0); }
		public Where_id_clauseContext where_id_clause() {
			return getRuleContext(Where_id_clauseContext.class,0);
		}
		public List<Where_generic_clauseContext> where_generic_clause() {
			return getRuleContexts(Where_generic_clauseContext.class);
		}
		public Where_generic_clauseContext where_generic_clause(int i) {
			return getRuleContext(Where_generic_clauseContext.class,i);
		}
		public DeletestmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_deletestmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterDeletestmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitDeletestmt(this);
		}
	}

	public final DeletestmtContext deletestmt() throws RecognitionException {
		DeletestmtContext _localctx = new DeletestmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_deletestmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(28);
			match(DELETE);
			setState(29);
			match(FROM);
			setState(30);
			selector();
			setState(31);
			match(WHERE);
			setState(33);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==KEY_ID) {
				{
				setState(32);
				where_id_clause();
				}
			}

			setState(38);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==WORD || _la==NUMBER) {
				{
				{
				setState(35);
				where_generic_clause();
				}
				}
				setState(40);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectstmtContext extends ParserRuleContext {
		public TerminalNode SELECT() { return getToken(SqlcommandParser.SELECT, 0); }
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class,0);
		}
		public TerminalNode FROM() { return getToken(SqlcommandParser.FROM, 0); }
		public TerminalNode WORD() { return getToken(SqlcommandParser.WORD, 0); }
		public TerminalNode WHERE() { return getToken(SqlcommandParser.WHERE, 0); }
		public Where_id_clauseContext where_id_clause() {
			return getRuleContext(Where_id_clauseContext.class,0);
		}
		public List<Where_generic_clauseContext> where_generic_clause() {
			return getRuleContexts(Where_generic_clauseContext.class);
		}
		public Where_generic_clauseContext where_generic_clause(int i) {
			return getRuleContext(Where_generic_clauseContext.class,i);
		}
		public SelectstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selectstmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterSelectstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitSelectstmt(this);
		}
	}

	public final SelectstmtContext selectstmt() throws RecognitionException {
		SelectstmtContext _localctx = new SelectstmtContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_selectstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			match(SELECT);
			setState(42);
			selector();
			setState(43);
			match(FROM);
			setState(44);
			match(WORD);
			setState(55);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHERE) {
				{
				setState(45);
				match(WHERE);
				setState(47);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KEY_ID) {
					{
					setState(46);
					where_id_clause();
					}
				}

				setState(52);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==WORD || _la==NUMBER) {
					{
					{
					setState(49);
					where_generic_clause();
					}
					}
					setState(54);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsertstmtContext extends ParserRuleContext {
		public TerminalNode INSERT() { return getToken(SqlcommandParser.INSERT, 0); }
		public TerminalNode INTO() { return getToken(SqlcommandParser.INTO, 0); }
		public TerminalNode WORD() { return getToken(SqlcommandParser.WORD, 0); }
		public TerminalNode VALUES() { return getToken(SqlcommandParser.VALUES, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<AlphanumericContext> alphanumeric() {
			return getRuleContexts(AlphanumericContext.class);
		}
		public AlphanumericContext alphanumeric(int i) {
			return getRuleContext(AlphanumericContext.class,i);
		}
		public List<TerminalNode> LIST_SEP() { return getTokens(SqlcommandParser.LIST_SEP); }
		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}
		public InsertstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insertstmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterInsertstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitInsertstmt(this);
		}
	}

	public final InsertstmtContext insertstmt() throws RecognitionException {
		InsertstmtContext _localctx = new InsertstmtContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_insertstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(57);
			match(INSERT);
			setState(58);
			match(INTO);
			setState(59);
			match(WORD);
			setState(71);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(60);
				match(T__0);
				setState(61);
				alphanumeric();
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(62);
					match(LIST_SEP);
					setState(63);
					alphanumeric();
					}
					}
					setState(68);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(69);
				match(T__1);
				}
			}

			setState(73);
			match(VALUES);
			setState(74);
			match(T__0);
			setState(75);
			value();
			setState(80);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LIST_SEP) {
				{
				{
				setState(76);
				match(LIST_SEP);
				setState(77);
				value();
				}
				}
				setState(82);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(83);
			match(T__1);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsertkeyvaluestmtContext extends ParserRuleContext {
		public TerminalNode INSERT() { return getToken(SqlcommandParser.INSERT, 0); }
		public TerminalNode INTO() { return getToken(SqlcommandParser.INTO, 0); }
		public TerminalNode WORD() { return getToken(SqlcommandParser.WORD, 0); }
		public TerminalNode VALUES() { return getToken(SqlcommandParser.VALUES, 0); }
		public List<ValueContext> value() {
			return getRuleContexts(ValueContext.class);
		}
		public ValueContext value(int i) {
			return getRuleContext(ValueContext.class,i);
		}
		public List<TerminalNode> LIST_SEP() { return getTokens(SqlcommandParser.LIST_SEP); }
		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}
		public TerminalNode KEY_ID() { return getToken(SqlcommandParser.KEY_ID, 0); }
		public TerminalNode VALUE_ID() { return getToken(SqlcommandParser.VALUE_ID, 0); }
		public InsertkeyvaluestmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_insertkeyvaluestmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterInsertkeyvaluestmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitInsertkeyvaluestmt(this);
		}
	}

	public final InsertkeyvaluestmtContext insertkeyvaluestmt() throws RecognitionException {
		InsertkeyvaluestmtContext _localctx = new InsertkeyvaluestmtContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_insertkeyvaluestmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(85);
			match(INSERT);
			setState(86);
			match(INTO);
			setState(87);
			match(WORD);
			setState(93);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(88);
				match(T__0);
				setState(89);
				match(KEY_ID);
				setState(90);
				match(LIST_SEP);
				setState(91);
				match(VALUE_ID);
				setState(92);
				match(T__1);
				}
			}

			setState(95);
			match(VALUES);
			setState(96);
			match(T__0);
			setState(97);
			value();
			setState(98);
			match(LIST_SEP);
			setState(99);
			value();
			setState(100);
			match(T__1);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public List<TerminalNode> WORD() { return getTokens(SqlcommandParser.WORD); }
		public TerminalNode WORD(int i) {
			return getToken(SqlcommandParser.WORD, i);
		}
		public List<TerminalNode> LIST_SEP() { return getTokens(SqlcommandParser.LIST_SEP); }
		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}
		public TerminalNode SELECT_ALL() { return getToken(SqlcommandParser.SELECT_ALL, 0); }
		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_selector; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitSelector(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_selector);
		int _la;
		try {
			setState(111);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case WORD:
				enterOuterAlt(_localctx, 1);
				{
				setState(102);
				match(WORD);
				setState(107);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(103);
					match(LIST_SEP);
					setState(104);
					match(WORD);
					}
					}
					setState(109);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case SELECT_ALL:
				enterOuterAlt(_localctx, 2);
				{
				setState(110);
				match(SELECT_ALL);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Where_generic_clauseContext extends ParserRuleContext {
		public List<AlphanumericContext> alphanumeric() {
			return getRuleContexts(AlphanumericContext.class);
		}
		public AlphanumericContext alphanumeric(int i) {
			return getRuleContext(AlphanumericContext.class,i);
		}
		public TerminalNode EQUALS_SIGN() { return getToken(SqlcommandParser.EQUALS_SIGN, 0); }
		public List<TerminalNode> SINGLE_QUOTE() { return getTokens(SqlcommandParser.SINGLE_QUOTE); }
		public TerminalNode SINGLE_QUOTE(int i) {
			return getToken(SqlcommandParser.SINGLE_QUOTE, i);
		}
		public Where_generic_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_where_generic_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterWhere_generic_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitWhere_generic_clause(this);
		}
	}

	public final Where_generic_clauseContext where_generic_clause() throws RecognitionException {
		Where_generic_clauseContext _localctx = new Where_generic_clauseContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_where_generic_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			alphanumeric();
			setState(114);
			match(EQUALS_SIGN);
			setState(116);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(115);
				match(SINGLE_QUOTE);
				}
			}

			setState(118);
			alphanumeric();
			setState(120);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(119);
				match(SINGLE_QUOTE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Where_id_clauseContext extends ParserRuleContext {
		public TerminalNode KEY_ID() { return getToken(SqlcommandParser.KEY_ID, 0); }
		public TerminalNode EQUALS_SIGN() { return getToken(SqlcommandParser.EQUALS_SIGN, 0); }
		public AlphanumericContext alphanumeric() {
			return getRuleContext(AlphanumericContext.class,0);
		}
		public List<TerminalNode> SINGLE_QUOTE() { return getTokens(SqlcommandParser.SINGLE_QUOTE); }
		public TerminalNode SINGLE_QUOTE(int i) {
			return getToken(SqlcommandParser.SINGLE_QUOTE, i);
		}
		public Where_id_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_where_id_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterWhere_id_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitWhere_id_clause(this);
		}
	}

	public final Where_id_clauseContext where_id_clause() throws RecognitionException {
		Where_id_clauseContext _localctx = new Where_id_clauseContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_where_id_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(122);
			match(KEY_ID);
			setState(123);
			match(EQUALS_SIGN);
			setState(125);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(124);
				match(SINGLE_QUOTE);
				}
			}

			setState(127);
			alphanumeric();
			setState(129);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(128);
				match(SINGLE_QUOTE);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ValueContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(SqlcommandParser.NUMBER, 0); }
		public StringliteralContext stringliteral() {
			return getRuleContext(StringliteralContext.class,0);
		}
		public ValueContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_value; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterValue(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitValue(this);
		}
	}

	public final ValueContext value() throws RecognitionException {
		ValueContext _localctx = new ValueContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_value);
		try {
			setState(133);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(131);
				match(NUMBER);
				}
				break;
			case SINGLE_QUOTE:
				enterOuterAlt(_localctx, 2);
				{
				setState(132);
				stringliteral();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StringliteralContext extends ParserRuleContext {
		public List<TerminalNode> SINGLE_QUOTE() { return getTokens(SqlcommandParser.SINGLE_QUOTE); }
		public TerminalNode SINGLE_QUOTE(int i) {
			return getToken(SqlcommandParser.SINGLE_QUOTE, i);
		}
		public AlphanumericContext alphanumeric() {
			return getRuleContext(AlphanumericContext.class,0);
		}
		public StringliteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stringliteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterStringliteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitStringliteral(this);
		}
	}

	public final StringliteralContext stringliteral() throws RecognitionException {
		StringliteralContext _localctx = new StringliteralContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_stringliteral);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			match(SINGLE_QUOTE);
			setState(136);
			alphanumeric();
			setState(137);
			match(SINGLE_QUOTE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AlphanumericContext extends ParserRuleContext {
		public List<TerminalNode> WORD() { return getTokens(SqlcommandParser.WORD); }
		public TerminalNode WORD(int i) {
			return getToken(SqlcommandParser.WORD, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(SqlcommandParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(SqlcommandParser.NUMBER, i);
		}
		public AlphanumericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_alphanumeric; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).enterAlphanumeric(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof SqlcommandListener ) ((SqlcommandListener)listener).exitAlphanumeric(this);
		}
	}

	public final AlphanumericContext alphanumeric() throws RecognitionException {
		AlphanumericContext _localctx = new AlphanumericContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_alphanumeric);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(140); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(139);
					_la = _input.LA(1);
					if ( !(_la==WORD || _la==NUMBER) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(142); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,17,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0014\u0091\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0003\u0000\u001b\b\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\"\b\u0001\u0001\u0001"+
		"\u0005\u0001%\b\u0001\n\u0001\f\u0001(\t\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u00020\b\u0002"+
		"\u0001\u0002\u0005\u00023\b\u0002\n\u0002\f\u00026\t\u0002\u0003\u0002"+
		"8\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0005\u0003A\b\u0003\n\u0003\f\u0003D\t\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u0003H\b\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003O\b\u0003\n\u0003\f\u0003"+
		"R\t\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004"+
		"^\b\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005"+
		"j\b\u0005\n\u0005\f\u0005m\t\u0005\u0001\u0005\u0003\u0005p\b\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0003\u0006u\b\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006y\b\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0003"+
		"\u0007~\b\u0007\u0001\u0007\u0001\u0007\u0003\u0007\u0082\b\u0007\u0001"+
		"\b\u0001\b\u0003\b\u0086\b\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0004"+
		"\n\u008d\b\n\u000b\n\f\n\u008e\u0001\n\u0000\u0000\u000b\u0000\u0002\u0004"+
		"\u0006\b\n\f\u000e\u0010\u0012\u0014\u0000\u0001\u0001\u0000\u0010\u0011"+
		"\u0099\u0000\u001a\u0001\u0000\u0000\u0000\u0002\u001c\u0001\u0000\u0000"+
		"\u0000\u0004)\u0001\u0000\u0000\u0000\u00069\u0001\u0000\u0000\u0000\b"+
		"U\u0001\u0000\u0000\u0000\no\u0001\u0000\u0000\u0000\fq\u0001\u0000\u0000"+
		"\u0000\u000ez\u0001\u0000\u0000\u0000\u0010\u0085\u0001\u0000\u0000\u0000"+
		"\u0012\u0087\u0001\u0000\u0000\u0000\u0014\u008c\u0001\u0000\u0000\u0000"+
		"\u0016\u001b\u0003\u0004\u0002\u0000\u0017\u001b\u0003\u0006\u0003\u0000"+
		"\u0018\u001b\u0003\b\u0004\u0000\u0019\u001b\u0003\u0002\u0001\u0000\u001a"+
		"\u0016\u0001\u0000\u0000\u0000\u001a\u0017\u0001\u0000\u0000\u0000\u001a"+
		"\u0018\u0001\u0000\u0000\u0000\u001a\u0019\u0001\u0000\u0000\u0000\u001b"+
		"\u0001\u0001\u0000\u0000\u0000\u001c\u001d\u0005\n\u0000\u0000\u001d\u001e"+
		"\u0005\u0007\u0000\u0000\u001e\u001f\u0003\n\u0005\u0000\u001f!\u0005"+
		"\f\u0000\u0000 \"\u0003\u000e\u0007\u0000! \u0001\u0000\u0000\u0000!\""+
		"\u0001\u0000\u0000\u0000\"&\u0001\u0000\u0000\u0000#%\u0003\f\u0006\u0000"+
		"$#\u0001\u0000\u0000\u0000%(\u0001\u0000\u0000\u0000&$\u0001\u0000\u0000"+
		"\u0000&\'\u0001\u0000\u0000\u0000\'\u0003\u0001\u0000\u0000\u0000(&\u0001"+
		"\u0000\u0000\u0000)*\u0005\u0006\u0000\u0000*+\u0003\n\u0005\u0000+,\u0005"+
		"\u0007\u0000\u0000,7\u0005\u0010\u0000\u0000-/\u0005\f\u0000\u0000.0\u0003"+
		"\u000e\u0007\u0000/.\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u0000"+
		"04\u0001\u0000\u0000\u000013\u0003\f\u0006\u000021\u0001\u0000\u0000\u0000"+
		"36\u0001\u0000\u0000\u000042\u0001\u0000\u0000\u000045\u0001\u0000\u0000"+
		"\u000058\u0001\u0000\u0000\u000064\u0001\u0000\u0000\u00007-\u0001\u0000"+
		"\u0000\u000078\u0001\u0000\u0000\u00008\u0005\u0001\u0000\u0000\u0000"+
		"9:\u0005\b\u0000\u0000:;\u0005\t\u0000\u0000;G\u0005\u0010\u0000\u0000"+
		"<=\u0005\u0001\u0000\u0000=B\u0003\u0014\n\u0000>?\u0005\u0003\u0000\u0000"+
		"?A\u0003\u0014\n\u0000@>\u0001\u0000\u0000\u0000AD\u0001\u0000\u0000\u0000"+
		"B@\u0001\u0000\u0000\u0000BC\u0001\u0000\u0000\u0000CE\u0001\u0000\u0000"+
		"\u0000DB\u0001\u0000\u0000\u0000EF\u0005\u0002\u0000\u0000FH\u0001\u0000"+
		"\u0000\u0000G<\u0001\u0000\u0000\u0000GH\u0001\u0000\u0000\u0000HI\u0001"+
		"\u0000\u0000\u0000IJ\u0005\u000b\u0000\u0000JK\u0005\u0001\u0000\u0000"+
		"KP\u0003\u0010\b\u0000LM\u0005\u0003\u0000\u0000MO\u0003\u0010\b\u0000"+
		"NL\u0001\u0000\u0000\u0000OR\u0001\u0000\u0000\u0000PN\u0001\u0000\u0000"+
		"\u0000PQ\u0001\u0000\u0000\u0000QS\u0001\u0000\u0000\u0000RP\u0001\u0000"+
		"\u0000\u0000ST\u0005\u0002\u0000\u0000T\u0007\u0001\u0000\u0000\u0000"+
		"UV\u0005\b\u0000\u0000VW\u0005\t\u0000\u0000W]\u0005\u0010\u0000\u0000"+
		"XY\u0005\u0001\u0000\u0000YZ\u0005\r\u0000\u0000Z[\u0005\u0003\u0000\u0000"+
		"[\\\u0005\u000e\u0000\u0000\\^\u0005\u0002\u0000\u0000]X\u0001\u0000\u0000"+
		"\u0000]^\u0001\u0000\u0000\u0000^_\u0001\u0000\u0000\u0000_`\u0005\u000b"+
		"\u0000\u0000`a\u0005\u0001\u0000\u0000ab\u0003\u0010\b\u0000bc\u0005\u0003"+
		"\u0000\u0000cd\u0003\u0010\b\u0000de\u0005\u0002\u0000\u0000e\t\u0001"+
		"\u0000\u0000\u0000fk\u0005\u0010\u0000\u0000gh\u0005\u0003\u0000\u0000"+
		"hj\u0005\u0010\u0000\u0000ig\u0001\u0000\u0000\u0000jm\u0001\u0000\u0000"+
		"\u0000ki\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000lp\u0001\u0000"+
		"\u0000\u0000mk\u0001\u0000\u0000\u0000np\u0005\u0004\u0000\u0000of\u0001"+
		"\u0000\u0000\u0000on\u0001\u0000\u0000\u0000p\u000b\u0001\u0000\u0000"+
		"\u0000qr\u0003\u0014\n\u0000rt\u0005\u0005\u0000\u0000su\u0005\u000f\u0000"+
		"\u0000ts\u0001\u0000\u0000\u0000tu\u0001\u0000\u0000\u0000uv\u0001\u0000"+
		"\u0000\u0000vx\u0003\u0014\n\u0000wy\u0005\u000f\u0000\u0000xw\u0001\u0000"+
		"\u0000\u0000xy\u0001\u0000\u0000\u0000y\r\u0001\u0000\u0000\u0000z{\u0005"+
		"\r\u0000\u0000{}\u0005\u0005\u0000\u0000|~\u0005\u000f\u0000\u0000}|\u0001"+
		"\u0000\u0000\u0000}~\u0001\u0000\u0000\u0000~\u007f\u0001\u0000\u0000"+
		"\u0000\u007f\u0081\u0003\u0014\n\u0000\u0080\u0082\u0005\u000f\u0000\u0000"+
		"\u0081\u0080\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000"+
		"\u0082\u000f\u0001\u0000\u0000\u0000\u0083\u0086\u0005\u0011\u0000\u0000"+
		"\u0084\u0086\u0003\u0012\t\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0085"+
		"\u0084\u0001\u0000\u0000\u0000\u0086\u0011\u0001\u0000\u0000\u0000\u0087"+
		"\u0088\u0005\u000f\u0000\u0000\u0088\u0089\u0003\u0014\n\u0000\u0089\u008a"+
		"\u0005\u000f\u0000\u0000\u008a\u0013\u0001\u0000\u0000\u0000\u008b\u008d"+
		"\u0007\u0000\u0000\u0000\u008c\u008b\u0001\u0000\u0000\u0000\u008d\u008e"+
		"\u0001\u0000\u0000\u0000\u008e\u008c\u0001\u0000\u0000\u0000\u008e\u008f"+
		"\u0001\u0000\u0000\u0000\u008f\u0015\u0001\u0000\u0000\u0000\u0012\u001a"+
		"!&/47BGP]kotx}\u0081\u0085\u008e";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}