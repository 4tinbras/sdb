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
		INSERT=8, INTO=9, VALUES=10, WHERE=11, KEY_ID=12, VALUE_ID=13, SINGLE_QUOTE=14, 
		WORD=15, NUMBER=16, TABULATOR=17, WHITESPACE=18, NEWLINE=19;
	public static final int
		RULE_sqlstmt = 0, RULE_selectstmt = 1, RULE_insertstmt = 2, RULE_insertkeyvaluestmt = 3, 
		RULE_selector = 4, RULE_where_generic_clause = 5, RULE_where_id_clause = 6, 
		RULE_value = 7, RULE_stringliteral = 8, RULE_alphanumeric = 9;
	private static String[] makeRuleNames() {
		return new String[] {
			"sqlstmt", "selectstmt", "insertstmt", "insertkeyvaluestmt", "selector", 
			"where_generic_clause", "where_id_clause", "value", "stringliteral", 
			"alphanumeric"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'('", "')'", null, null, null, "'SELECT'", "'FROM'", "'INSERT'", 
			"'INTO'", "'VALUES'", "'WHERE'", "'_ID'", "'_VALUE'", "'''", null, null, 
			null, "' '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, "LIST_SEP", "SELECT_ALL", "EQUALS_SIGN", "SELECT", 
			"FROM", "INSERT", "INTO", "VALUES", "WHERE", "KEY_ID", "VALUE_ID", "SINGLE_QUOTE", 
			"WORD", "NUMBER", "TABULATOR", "WHITESPACE", "NEWLINE"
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
			setState(23);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(20);
				selectstmt();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(21);
				insertstmt();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(22);
				insertkeyvaluestmt();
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
		enterRule(_localctx, 2, RULE_selectstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(25);
			match(SELECT);
			setState(26);
			selector();
			setState(27);
			match(FROM);
			setState(28);
			match(WORD);
			setState(39);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHERE) {
				{
				setState(29);
				match(WHERE);
				setState(31);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KEY_ID) {
					{
					setState(30);
					where_id_clause();
					}
				}

				setState(36);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==WORD || _la==NUMBER) {
					{
					{
					setState(33);
					where_generic_clause();
					}
					}
					setState(38);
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
		enterRule(_localctx, 4, RULE_insertstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(41);
			match(INSERT);
			setState(42);
			match(INTO);
			setState(43);
			match(WORD);
			setState(55);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(44);
				match(T__0);
				setState(45);
				alphanumeric();
				setState(50);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(46);
					match(LIST_SEP);
					setState(47);
					alphanumeric();
					}
					}
					setState(52);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(53);
				match(T__1);
				}
			}

			setState(57);
			match(VALUES);
			setState(58);
			match(T__0);
			setState(59);
			value();
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LIST_SEP) {
				{
				{
				setState(60);
				match(LIST_SEP);
				setState(61);
				value();
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(67);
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
		enterRule(_localctx, 6, RULE_insertkeyvaluestmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(69);
			match(INSERT);
			setState(70);
			match(INTO);
			setState(71);
			match(WORD);
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(72);
				match(T__0);
				setState(73);
				match(KEY_ID);
				setState(74);
				match(LIST_SEP);
				setState(75);
				match(VALUE_ID);
				setState(76);
				match(T__1);
				}
			}

			setState(79);
			match(VALUES);
			setState(80);
			match(T__0);
			setState(81);
			value();
			setState(82);
			match(LIST_SEP);
			setState(83);
			value();
			setState(84);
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
		enterRule(_localctx, 8, RULE_selector);
		int _la;
		try {
			setState(95);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case WORD:
				enterOuterAlt(_localctx, 1);
				{
				setState(86);
				match(WORD);
				setState(91);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(87);
					match(LIST_SEP);
					setState(88);
					match(WORD);
					}
					}
					setState(93);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case SELECT_ALL:
				enterOuterAlt(_localctx, 2);
				{
				setState(94);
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
		enterRule(_localctx, 10, RULE_where_generic_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(97);
			alphanumeric();
			setState(98);
			match(EQUALS_SIGN);
			setState(100);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(99);
				match(SINGLE_QUOTE);
				}
			}

			setState(102);
			alphanumeric();
			setState(104);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(103);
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
		enterRule(_localctx, 12, RULE_where_id_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(106);
			match(KEY_ID);
			setState(107);
			match(EQUALS_SIGN);
			setState(109);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(108);
				match(SINGLE_QUOTE);
				}
			}

			setState(111);
			alphanumeric();
			setState(113);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(112);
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
		enterRule(_localctx, 14, RULE_value);
		try {
			setState(117);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NUMBER:
				enterOuterAlt(_localctx, 1);
				{
				setState(115);
				match(NUMBER);
				}
				break;
			case SINGLE_QUOTE:
				enterOuterAlt(_localctx, 2);
				{
				setState(116);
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
		enterRule(_localctx, 16, RULE_stringliteral);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(119);
			match(SINGLE_QUOTE);
			setState(120);
			alphanumeric();
			setState(121);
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
		enterRule(_localctx, 18, RULE_alphanumeric);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(124); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(123);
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
				setState(126); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,15,_ctx);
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
		"\u0004\u0001\u0013\u0081\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0001\u0000\u0001\u0000\u0001\u0000\u0003"+
		"\u0000\u0018\b\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0003\u0001 \b\u0001\u0001\u0001\u0005\u0001#\b\u0001"+
		"\n\u0001\f\u0001&\t\u0001\u0003\u0001(\b\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002"+
		"1\b\u0002\n\u0002\f\u00024\t\u0002\u0001\u0002\u0001\u0002\u0003\u0002"+
		"8\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0005\u0002?\b\u0002\n\u0002\f\u0002B\t\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0003\u0003N\b\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0005\u0004Z\b\u0004\n\u0004\f\u0004]\t\u0004"+
		"\u0001\u0004\u0003\u0004`\b\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0003\u0005e\b\u0005\u0001\u0005\u0001\u0005\u0003\u0005i\b\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0003\u0006n\b\u0006\u0001\u0006\u0001"+
		"\u0006\u0003\u0006r\b\u0006\u0001\u0007\u0001\u0007\u0003\u0007v\b\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0004\t}\b\t\u000b\t\f\t~\u0001"+
		"\t\u0000\u0000\n\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0000"+
		"\u0001\u0001\u0000\u000f\u0010\u0087\u0000\u0017\u0001\u0000\u0000\u0000"+
		"\u0002\u0019\u0001\u0000\u0000\u0000\u0004)\u0001\u0000\u0000\u0000\u0006"+
		"E\u0001\u0000\u0000\u0000\b_\u0001\u0000\u0000\u0000\na\u0001\u0000\u0000"+
		"\u0000\fj\u0001\u0000\u0000\u0000\u000eu\u0001\u0000\u0000\u0000\u0010"+
		"w\u0001\u0000\u0000\u0000\u0012|\u0001\u0000\u0000\u0000\u0014\u0018\u0003"+
		"\u0002\u0001\u0000\u0015\u0018\u0003\u0004\u0002\u0000\u0016\u0018\u0003"+
		"\u0006\u0003\u0000\u0017\u0014\u0001\u0000\u0000\u0000\u0017\u0015\u0001"+
		"\u0000\u0000\u0000\u0017\u0016\u0001\u0000\u0000\u0000\u0018\u0001\u0001"+
		"\u0000\u0000\u0000\u0019\u001a\u0005\u0006\u0000\u0000\u001a\u001b\u0003"+
		"\b\u0004\u0000\u001b\u001c\u0005\u0007\u0000\u0000\u001c\'\u0005\u000f"+
		"\u0000\u0000\u001d\u001f\u0005\u000b\u0000\u0000\u001e \u0003\f\u0006"+
		"\u0000\u001f\u001e\u0001\u0000\u0000\u0000\u001f \u0001\u0000\u0000\u0000"+
		" $\u0001\u0000\u0000\u0000!#\u0003\n\u0005\u0000\"!\u0001\u0000\u0000"+
		"\u0000#&\u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000\u0000$%\u0001\u0000"+
		"\u0000\u0000%(\u0001\u0000\u0000\u0000&$\u0001\u0000\u0000\u0000\'\u001d"+
		"\u0001\u0000\u0000\u0000\'(\u0001\u0000\u0000\u0000(\u0003\u0001\u0000"+
		"\u0000\u0000)*\u0005\b\u0000\u0000*+\u0005\t\u0000\u0000+7\u0005\u000f"+
		"\u0000\u0000,-\u0005\u0001\u0000\u0000-2\u0003\u0012\t\u0000./\u0005\u0003"+
		"\u0000\u0000/1\u0003\u0012\t\u00000.\u0001\u0000\u0000\u000014\u0001\u0000"+
		"\u0000\u000020\u0001\u0000\u0000\u000023\u0001\u0000\u0000\u000035\u0001"+
		"\u0000\u0000\u000042\u0001\u0000\u0000\u000056\u0005\u0002\u0000\u0000"+
		"68\u0001\u0000\u0000\u00007,\u0001\u0000\u0000\u000078\u0001\u0000\u0000"+
		"\u000089\u0001\u0000\u0000\u00009:\u0005\n\u0000\u0000:;\u0005\u0001\u0000"+
		"\u0000;@\u0003\u000e\u0007\u0000<=\u0005\u0003\u0000\u0000=?\u0003\u000e"+
		"\u0007\u0000><\u0001\u0000\u0000\u0000?B\u0001\u0000\u0000\u0000@>\u0001"+
		"\u0000\u0000\u0000@A\u0001\u0000\u0000\u0000AC\u0001\u0000\u0000\u0000"+
		"B@\u0001\u0000\u0000\u0000CD\u0005\u0002\u0000\u0000D\u0005\u0001\u0000"+
		"\u0000\u0000EF\u0005\b\u0000\u0000FG\u0005\t\u0000\u0000GM\u0005\u000f"+
		"\u0000\u0000HI\u0005\u0001\u0000\u0000IJ\u0005\f\u0000\u0000JK\u0005\u0003"+
		"\u0000\u0000KL\u0005\r\u0000\u0000LN\u0005\u0002\u0000\u0000MH\u0001\u0000"+
		"\u0000\u0000MN\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000OP\u0005"+
		"\n\u0000\u0000PQ\u0005\u0001\u0000\u0000QR\u0003\u000e\u0007\u0000RS\u0005"+
		"\u0003\u0000\u0000ST\u0003\u000e\u0007\u0000TU\u0005\u0002\u0000\u0000"+
		"U\u0007\u0001\u0000\u0000\u0000V[\u0005\u000f\u0000\u0000WX\u0005\u0003"+
		"\u0000\u0000XZ\u0005\u000f\u0000\u0000YW\u0001\u0000\u0000\u0000Z]\u0001"+
		"\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000"+
		"\\`\u0001\u0000\u0000\u0000][\u0001\u0000\u0000\u0000^`\u0005\u0004\u0000"+
		"\u0000_V\u0001\u0000\u0000\u0000_^\u0001\u0000\u0000\u0000`\t\u0001\u0000"+
		"\u0000\u0000ab\u0003\u0012\t\u0000bd\u0005\u0005\u0000\u0000ce\u0005\u000e"+
		"\u0000\u0000dc\u0001\u0000\u0000\u0000de\u0001\u0000\u0000\u0000ef\u0001"+
		"\u0000\u0000\u0000fh\u0003\u0012\t\u0000gi\u0005\u000e\u0000\u0000hg\u0001"+
		"\u0000\u0000\u0000hi\u0001\u0000\u0000\u0000i\u000b\u0001\u0000\u0000"+
		"\u0000jk\u0005\f\u0000\u0000km\u0005\u0005\u0000\u0000ln\u0005\u000e\u0000"+
		"\u0000ml\u0001\u0000\u0000\u0000mn\u0001\u0000\u0000\u0000no\u0001\u0000"+
		"\u0000\u0000oq\u0003\u0012\t\u0000pr\u0005\u000e\u0000\u0000qp\u0001\u0000"+
		"\u0000\u0000qr\u0001\u0000\u0000\u0000r\r\u0001\u0000\u0000\u0000sv\u0005"+
		"\u0010\u0000\u0000tv\u0003\u0010\b\u0000us\u0001\u0000\u0000\u0000ut\u0001"+
		"\u0000\u0000\u0000v\u000f\u0001\u0000\u0000\u0000wx\u0005\u000e\u0000"+
		"\u0000xy\u0003\u0012\t\u0000yz\u0005\u000e\u0000\u0000z\u0011\u0001\u0000"+
		"\u0000\u0000{}\u0007\u0000\u0000\u0000|{\u0001\u0000\u0000\u0000}~\u0001"+
		"\u0000\u0000\u0000~|\u0001\u0000\u0000\u0000~\u007f\u0001\u0000\u0000"+
		"\u0000\u007f\u0013\u0001\u0000\u0000\u0000\u0010\u0017\u001f$\'27@M[_"+
		"dhmqu~";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}