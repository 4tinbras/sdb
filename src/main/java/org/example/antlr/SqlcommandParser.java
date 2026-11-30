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
    static {
        RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION);
    }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
            new PredictionContextCache();
	public static final int
			T__0 = 1, T__1 = 2, LIST_SEP = 3, SELECT_ALL = 4, EQUALS_SIGN = 5, SELECT = 6, FROM = 7,
			INSERT = 8, INTO = 9, VALUES = 10, WHERE = 11, KEY_ID = 12, SINGLE_QUOTE = 13, WORD = 14,
			NUMBER = 15, TABULATOR = 16, WHITESPACE = 17, NEWLINE = 18;
	public static final int
			RULE_sqlstmt = 0, RULE_selectstmt = 1, RULE_insertstmt = 2, RULE_selector = 3,
			RULE_where_generic_clause = 4, RULE_where_id_clause = 5, RULE_alphanumeric = 6;
	private static String[] makeRuleNames() {
		return new String[]{
				"sqlstmt", "selectstmt", "insertstmt", "selector", "where_generic_clause",
				"where_id_clause", "alphanumeric"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[]{
				null, "'('", "')'", null, null, null, "'SELECT'", "'FROM'", "'INSERT'",
				"'INTO'", "'VALUES'", "'WHERE'", "'_ID'", "'''", null, null, null, "' '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[]{
				null, null, null, "LIST_SEP", "SELECT_ALL", "EQUALS_SIGN", "SELECT",
				"FROM", "INSERT", "INTO", "VALUES", "WHERE", "KEY_ID", "SINGLE_QUOTE",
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
	public String getGrammarFileName() {
		return "Sqlcommand.g4";
	}

	@Override
	public String[] getRuleNames() {
		return ruleNames;
	}

	@Override
	public String getSerializedATN() {
		return _serializedATN;
	}

	@Override
	public ATN getATN() {
		return _ATN;
	}

	public SqlcommandParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SqlstmtContext extends ParserRuleContext {
		public SelectstmtContext selectstmt() {
			return getRuleContext(SelectstmtContext.class, 0);
		}

		public InsertstmtContext insertstmt() {
			return getRuleContext(InsertstmtContext.class, 0);
		}

		public SqlstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_sqlstmt;
		}
		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterSqlstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitSqlstmt(this);
		}
	}

	public final SqlstmtContext sqlstmt() throws RecognitionException {
		SqlstmtContext _localctx = new SqlstmtContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_sqlstmt);
		try {
			setState(16);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
				case SELECT:
					enterOuterAlt(_localctx, 1);
				{
					setState(14);
					selectstmt();
				}
				break;
				case INSERT:
					enterOuterAlt(_localctx, 2);
				{
					setState(15);
					insertstmt();
				}
				break;
				default:
					throw new NoViableAltException(this);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectstmtContext extends ParserRuleContext {
		public TerminalNode SELECT() {
			return getToken(SqlcommandParser.SELECT, 0);
		}
		public SelectorContext selector() {
			return getRuleContext(SelectorContext.class, 0);
		}

		public TerminalNode FROM() {
			return getToken(SqlcommandParser.FROM, 0);
		}

		public TerminalNode WORD() {
			return getToken(SqlcommandParser.WORD, 0);
		}

		public TerminalNode WHERE() {
			return getToken(SqlcommandParser.WHERE, 0);
		}

		public Where_id_clauseContext where_id_clause() {
			return getRuleContext(Where_id_clauseContext.class, 0);
		}

		public List<Where_generic_clauseContext> where_generic_clause() {
			return getRuleContexts(Where_generic_clauseContext.class);
		}

		public Where_generic_clauseContext where_generic_clause(int i) {
			return getRuleContext(Where_generic_clauseContext.class, i);
		}
		public SelectstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_selectstmt;
		}
		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterSelectstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitSelectstmt(this);
		}
	}

	public final SelectstmtContext selectstmt() throws RecognitionException {
		SelectstmtContext _localctx = new SelectstmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_selectstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(18);
				match(SELECT);
				setState(19);
				selector();
				setState(20);
				match(FROM);
				setState(21);
				match(WORD);
				setState(32);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == WHERE) {
					{
						setState(22);
						match(WHERE);
						setState(24);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if (_la == KEY_ID) {
							{
								setState(23);
								where_id_clause();
							}
						}

						setState(29);
						_errHandler.sync(this);
						_la = _input.LA(1);
						while (_la == WORD || _la == NUMBER) {
							{
								{
									setState(26);
									where_generic_clause();
								}
							}
							setState(31);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
					}
				}

			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class InsertstmtContext extends ParserRuleContext {
		public TerminalNode INSERT() {
			return getToken(SqlcommandParser.INSERT, 0);
		}

		public TerminalNode INTO() {
			return getToken(SqlcommandParser.INTO, 0);
		}

		public List<TerminalNode> WORD() {
			return getTokens(SqlcommandParser.WORD);
		}

		public TerminalNode WORD(int i) {
			return getToken(SqlcommandParser.WORD, i);
		}

		public TerminalNode VALUES() {
			return getToken(SqlcommandParser.VALUES, 0);
		}

		public List<TerminalNode> LIST_SEP() {
			return getTokens(SqlcommandParser.LIST_SEP);
		}
		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}
		public InsertstmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_insertstmt;
		}
		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterInsertstmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitInsertstmt(this);
		}
	}

	public final InsertstmtContext insertstmt() throws RecognitionException {
		InsertstmtContext _localctx = new InsertstmtContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_insertstmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(34);
				match(INSERT);
				setState(35);
				match(INTO);
				setState(36);
				match(WORD);
				setState(47);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == T__0) {
					{
						setState(37);
						match(T__0);
						setState(38);
						match(WORD);
						setState(43);
				_errHandler.sync(this);
				_la = _input.LA(1);
						while (_la == LIST_SEP) {
					{
						{
							setState(39);
							match(LIST_SEP);
							setState(40);
							match(WORD);
						}
					}
							setState(45);
							_errHandler.sync(this);
							_la = _input.LA(1);
						}
						setState(46);
						match(T__1);
					}
				}

				setState(49);
				match(VALUES);
				setState(50);
				match(T__0);
				setState(51);
				match(WORD);
				setState(56);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la == LIST_SEP) {
					{
						{
							setState(52);
							match(LIST_SEP);
							setState(53);
							match(WORD);
						}
					}
					setState(58);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(59);
				match(T__1);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SelectorContext extends ParserRuleContext {
		public List<TerminalNode> WORD() {
			return getTokens(SqlcommandParser.WORD);
		}

		public TerminalNode WORD(int i) {
			return getToken(SqlcommandParser.WORD, i);
		}

		public List<TerminalNode> LIST_SEP() {
			return getTokens(SqlcommandParser.LIST_SEP);
		}

		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}

		public TerminalNode SELECT_ALL() {
			return getToken(SqlcommandParser.SELECT_ALL, 0);
		}

		public SelectorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_selector;
		}
		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterSelector(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitSelector(this);
		}
	}

	public final SelectorContext selector() throws RecognitionException {
		SelectorContext _localctx = new SelectorContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_selector);
		int _la;
		try {
			setState(70);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
				case WORD:
					enterOuterAlt(_localctx, 1);
				{
					setState(61);
					match(WORD);
					setState(66);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la == LIST_SEP) {
						{
							{
								setState(62);
								match(LIST_SEP);
								setState(63);
								match(WORD);
							}
						}
						setState(68);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
				}
				break;
				case SELECT_ALL:
					enterOuterAlt(_localctx, 2);
				{
					setState(69);
					match(SELECT_ALL);
				}
				break;
				default:
					throw new NoViableAltException(this);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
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
			return getRuleContext(AlphanumericContext.class, i);
		}

		public TerminalNode EQUALS_SIGN() {
			return getToken(SqlcommandParser.EQUALS_SIGN, 0);
		}

		public List<TerminalNode> SINGLE_QUOTE() {
			return getTokens(SqlcommandParser.SINGLE_QUOTE);
		}

		public TerminalNode SINGLE_QUOTE(int i) {
			return getToken(SqlcommandParser.SINGLE_QUOTE, i);
		}

		public Where_generic_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_where_generic_clause;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterWhere_generic_clause(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitWhere_generic_clause(this);
		}
	}

	public final Where_generic_clauseContext where_generic_clause() throws RecognitionException {
		Where_generic_clauseContext _localctx = new Where_generic_clauseContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_where_generic_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(72);
				alphanumeric();
				setState(73);
				match(EQUALS_SIGN);
				setState(75);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == SINGLE_QUOTE) {
					{
						setState(74);
						match(SINGLE_QUOTE);
					}
				}

				setState(77);
				alphanumeric();
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == SINGLE_QUOTE) {
					{
						setState(78);
						match(SINGLE_QUOTE);
					}
				}

			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Where_id_clauseContext extends ParserRuleContext {
		public TerminalNode KEY_ID() {
			return getToken(SqlcommandParser.KEY_ID, 0);
		}

		public TerminalNode EQUALS_SIGN() {
			return getToken(SqlcommandParser.EQUALS_SIGN, 0);
		}

		public AlphanumericContext alphanumeric() {
			return getRuleContext(AlphanumericContext.class, 0);
		}

		public List<TerminalNode> SINGLE_QUOTE() {
			return getTokens(SqlcommandParser.SINGLE_QUOTE);
		}

		public TerminalNode SINGLE_QUOTE(int i) {
			return getToken(SqlcommandParser.SINGLE_QUOTE, i);
		}

		public Where_id_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_where_id_clause;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterWhere_id_clause(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitWhere_id_clause(this);
		}
	}

	public final Where_id_clauseContext where_id_clause() throws RecognitionException {
		Where_id_clauseContext _localctx = new Where_id_clauseContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_where_id_clause);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
				setState(81);
				match(KEY_ID);
				setState(82);
				match(EQUALS_SIGN);
				setState(84);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == SINGLE_QUOTE) {
					{
						setState(83);
						match(SINGLE_QUOTE);
					}
				}

				setState(86);
				alphanumeric();
				setState(88);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la == SINGLE_QUOTE) {
					{
						setState(87);
						match(SINGLE_QUOTE);
					}
				}

			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AlphanumericContext extends ParserRuleContext {
		public List<TerminalNode> WORD() {
			return getTokens(SqlcommandParser.WORD);
		}

		public TerminalNode WORD(int i) {
			return getToken(SqlcommandParser.WORD, i);
		}

		public List<TerminalNode> NUMBER() {
			return getTokens(SqlcommandParser.NUMBER);
		}

		public TerminalNode NUMBER(int i) {
			return getToken(SqlcommandParser.NUMBER, i);
		}

		public AlphanumericContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}

		@Override
		public int getRuleIndex() {
			return RULE_alphanumeric;
		}

		@Override
		public void enterRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).enterAlphanumeric(this);
		}

		@Override
		public void exitRule(ParseTreeListener listener) {
			if (listener instanceof SqlcommandListener) ((SqlcommandListener) listener).exitAlphanumeric(this);
		}
	}

	public final AlphanumericContext alphanumeric() throws RecognitionException {
		AlphanumericContext _localctx = new AlphanumericContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_alphanumeric);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
				setState(91);
				_errHandler.sync(this);
				_alt = 1;
				do {
					switch (_alt) {
						case 1: {
							{
								setState(90);
								_la = _input.LA(1);
								if (!(_la == WORD || _la == NUMBER)) {
									_errHandler.recoverInline(this);
								} else {
									if (_input.LA(1) == Token.EOF) matchedEOF = true;
									_errHandler.reportMatch(this);
									consume();
								}
							}
						}
						break;
						default:
							throw new NoViableAltException(this);
					}
					setState(93);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input, 13, _ctx);
				} while (_alt != 2 && _alt != org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER);
			}
		} catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		} finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
			"\u0004\u0001\u0012`\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002" +
					"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002" +
					"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0001\u0000\u0001\u0000\u0003" +
					"\u0000\u0011\b\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001" +
					"\u0001\u0001\u0001\u0003\u0001\u0019\b\u0001\u0001\u0001\u0005\u0001\u001c" +
					"\b\u0001\n\u0001\f\u0001\u001f\t\u0001\u0003\u0001!\b\u0001\u0001\u0002" +
					"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002" +
					"\u0005\u0002*\b\u0002\n\u0002\f\u0002-\t\u0002\u0001\u0002\u0003\u0002" +
					"0\b\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002" +
					"\u0005\u00027\b\u0002\n\u0002\f\u0002:\t\u0002\u0001\u0002\u0001\u0002" +
					"\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u0003A\b\u0003\n\u0003\f\u0003" +
					"D\t\u0003\u0001\u0003\u0003\u0003G\b\u0003\u0001\u0004\u0001\u0004\u0001" +
					"\u0004\u0003\u0004L\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004P\b\u0004" +
					"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005U\b\u0005\u0001\u0005" +
					"\u0001\u0005\u0003\u0005Y\b\u0005\u0001\u0006\u0004\u0006\\\b\u0006\u000b" +
					"\u0006\f\u0006]\u0001\u0006\u0000\u0000\u0007\u0000\u0002\u0004\u0006" +
					"\b\n\f\u0000\u0001\u0001\u0000\u000e\u000ff\u0000\u0010\u0001\u0000\u0000" +
					"\u0000\u0002\u0012\u0001\u0000\u0000\u0000\u0004\"\u0001\u0000\u0000\u0000" +
					"\u0006F\u0001\u0000\u0000\u0000\bH\u0001\u0000\u0000\u0000\nQ\u0001\u0000" +
					"\u0000\u0000\f[\u0001\u0000\u0000\u0000\u000e\u0011\u0003\u0002\u0001" +
					"\u0000\u000f\u0011\u0003\u0004\u0002\u0000\u0010\u000e\u0001\u0000\u0000" +
					"\u0000\u0010\u000f\u0001\u0000\u0000\u0000\u0011\u0001\u0001\u0000\u0000" +
					"\u0000\u0012\u0013\u0005\u0006\u0000\u0000\u0013\u0014\u0003\u0006\u0003" +
					"\u0000\u0014\u0015\u0005\u0007\u0000\u0000\u0015 \u0005\u000e\u0000\u0000" +
					"\u0016\u0018\u0005\u000b\u0000\u0000\u0017\u0019\u0003\n\u0005\u0000\u0018" +
					"\u0017\u0001\u0000\u0000\u0000\u0018\u0019\u0001\u0000\u0000\u0000\u0019" +
					"\u001d\u0001\u0000\u0000\u0000\u001a\u001c\u0003\b\u0004\u0000\u001b\u001a" +
					"\u0001\u0000\u0000\u0000\u001c\u001f\u0001\u0000\u0000\u0000\u001d\u001b" +
					"\u0001\u0000\u0000\u0000\u001d\u001e\u0001\u0000\u0000\u0000\u001e!\u0001" +
					"\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000 \u0016\u0001\u0000" +
					"\u0000\u0000 !\u0001\u0000\u0000\u0000!\u0003\u0001\u0000\u0000\u0000" +
					"\"#\u0005\b\u0000\u0000#$\u0005\t\u0000\u0000$/\u0005\u000e\u0000\u0000" +
					"%&\u0005\u0001\u0000\u0000&+\u0005\u000e\u0000\u0000\'(\u0005\u0003\u0000" +
					"\u0000(*\u0005\u000e\u0000\u0000)\'\u0001\u0000\u0000\u0000*-\u0001\u0000" +
					"\u0000\u0000+)\u0001\u0000\u0000\u0000+,\u0001\u0000\u0000\u0000,.\u0001" +
					"\u0000\u0000\u0000-+\u0001\u0000\u0000\u0000.0\u0005\u0002\u0000\u0000" +
					"/%\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u000001\u0001\u0000\u0000" +
					"\u000012\u0005\n\u0000\u000023\u0005\u0001\u0000\u000038\u0005\u000e\u0000" +
					"\u000045\u0005\u0003\u0000\u000057\u0005\u000e\u0000\u000064\u0001\u0000" +
					"\u0000\u00007:\u0001\u0000\u0000\u000086\u0001\u0000\u0000\u000089\u0001" +
					"\u0000\u0000\u00009;\u0001\u0000\u0000\u0000:8\u0001\u0000\u0000\u0000" +
					";<\u0005\u0002\u0000\u0000<\u0005\u0001\u0000\u0000\u0000=B\u0005\u000e" +
					"\u0000\u0000>?\u0005\u0003\u0000\u0000?A\u0005\u000e\u0000\u0000@>\u0001" +
					"\u0000\u0000\u0000AD\u0001\u0000\u0000\u0000B@\u0001\u0000\u0000\u0000" +
					"BC\u0001\u0000\u0000\u0000CG\u0001\u0000\u0000\u0000DB\u0001\u0000\u0000" +
					"\u0000EG\u0005\u0004\u0000\u0000F=\u0001\u0000\u0000\u0000FE\u0001\u0000" +
					"\u0000\u0000G\u0007\u0001\u0000\u0000\u0000HI\u0003\f\u0006\u0000IK\u0005" +
					"\u0005\u0000\u0000JL\u0005\r\u0000\u0000KJ\u0001\u0000\u0000\u0000KL\u0001" +
					"\u0000\u0000\u0000LM\u0001\u0000\u0000\u0000MO\u0003\f\u0006\u0000NP\u0005" +
					"\r\u0000\u0000ON\u0001\u0000\u0000\u0000OP\u0001\u0000\u0000\u0000P\t" +
					"\u0001\u0000\u0000\u0000QR\u0005\f\u0000\u0000RT\u0005\u0005\u0000\u0000" +
					"SU\u0005\r\u0000\u0000TS\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000" +
					"UV\u0001\u0000\u0000\u0000VX\u0003\f\u0006\u0000WY\u0005\r\u0000\u0000" +
					"XW\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000\u0000Y\u000b\u0001\u0000" +
					"\u0000\u0000Z\\\u0007\u0000\u0000\u0000[Z\u0001\u0000\u0000\u0000\\]\u0001" +
					"\u0000\u0000\u0000][\u0001\u0000\u0000\u0000]^\u0001\u0000\u0000\u0000" +
					"^\r\u0001\u0000\u0000\u0000\u000e\u0010\u0018\u001d +/8BFKOTX]";
	public static final ATN _ATN =
            new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}