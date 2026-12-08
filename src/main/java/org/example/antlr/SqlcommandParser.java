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
		RULE_alphanumeric = 7;
	private static String[] makeRuleNames() {
		return new String[] {
			"sqlstmt", "selectstmt", "insertstmt", "insertkeyvaluestmt", "selector", 
			"where_generic_clause", "where_id_clause", "alphanumeric"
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
			setState(19);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(16);
				selectstmt();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(17);
				insertstmt();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(18);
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
			setState(21);
			match(SELECT);
			setState(22);
			selector();
			setState(23);
			match(FROM);
			setState(24);
			match(WORD);
			setState(35);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==WHERE) {
				{
				setState(25);
				match(WHERE);
				setState(27);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==KEY_ID) {
					{
					setState(26);
					where_id_clause();
					}
				}

				setState(32);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==WORD || _la==NUMBER) {
					{
					{
					setState(29);
					where_generic_clause();
					}
					}
					setState(34);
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
			setState(37);
			match(INSERT);
			setState(38);
			match(INTO);
			setState(39);
			match(WORD);
			setState(51);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(40);
				match(T__0);
				setState(41);
				alphanumeric();
				setState(46);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(42);
					match(LIST_SEP);
					setState(43);
					alphanumeric();
					}
					}
					setState(48);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(49);
				match(T__1);
				}
			}

			setState(53);
			match(VALUES);
			setState(54);
			match(T__0);
			setState(55);
			alphanumeric();
			setState(60);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LIST_SEP) {
				{
				{
				setState(56);
				match(LIST_SEP);
				setState(57);
				alphanumeric();
				}
				}
				setState(62);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(63);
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
		public List<AlphanumericContext> alphanumeric() {
			return getRuleContexts(AlphanumericContext.class);
		}
		public AlphanumericContext alphanumeric(int i) {
			return getRuleContext(AlphanumericContext.class,i);
		}
		public TerminalNode KEY_ID() { return getToken(SqlcommandParser.KEY_ID, 0); }
		public List<TerminalNode> LIST_SEP() { return getTokens(SqlcommandParser.LIST_SEP); }
		public TerminalNode LIST_SEP(int i) {
			return getToken(SqlcommandParser.LIST_SEP, i);
		}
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
			setState(65);
			match(INSERT);
			setState(66);
			match(INTO);
			setState(67);
			match(WORD);
			setState(73);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==T__0) {
				{
				setState(68);
				match(T__0);
				setState(69);
				match(KEY_ID);
				setState(70);
				match(LIST_SEP);
				setState(71);
				match(VALUE_ID);
				setState(72);
				match(T__1);
				}
			}

			setState(75);
			match(VALUES);
			setState(76);
			match(T__0);
			setState(77);
			alphanumeric();
			setState(82);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==LIST_SEP) {
				{
				{
				setState(78);
				match(LIST_SEP);
				setState(79);
				alphanumeric();
				}
				}
				setState(84);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(85);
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
			setState(96);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case WORD:
				enterOuterAlt(_localctx, 1);
				{
				setState(87);
				match(WORD);
				setState(92);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==LIST_SEP) {
					{
					{
					setState(88);
					match(LIST_SEP);
					setState(89);
					match(WORD);
					}
					}
					setState(94);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case SELECT_ALL:
				enterOuterAlt(_localctx, 2);
				{
				setState(95);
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
			setState(98);
			alphanumeric();
			setState(99);
			match(EQUALS_SIGN);
			setState(101);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(100);
				match(SINGLE_QUOTE);
				}
			}

			setState(103);
			alphanumeric();
			setState(105);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(104);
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
			setState(107);
			match(KEY_ID);
			setState(108);
			match(EQUALS_SIGN);
			setState(110);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(109);
				match(SINGLE_QUOTE);
				}
			}

			setState(112);
			alphanumeric();
			setState(114);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==SINGLE_QUOTE) {
				{
				setState(113);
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
		enterRule(_localctx, 14, RULE_alphanumeric);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(117); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(116);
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
				setState(119); 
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
		"\u0004\u0001\u0013z\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0001"+
		"\u0000\u0001\u0000\u0001\u0000\u0003\u0000\u0014\b\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001\u001c"+
		"\b\u0001\u0001\u0001\u0005\u0001\u001f\b\u0001\n\u0001\f\u0001\"\t\u0001"+
		"\u0003\u0001$\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002-\b\u0002\n\u0002\f\u0002"+
		"0\t\u0002\u0001\u0002\u0001\u0002\u0003\u00024\b\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002;\b\u0002\n\u0002"+
		"\f\u0002>\t\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003"+
		"\u0003J\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003Q\b\u0003\n\u0003\f\u0003T\t\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004[\b\u0004\n\u0004"+
		"\f\u0004^\t\u0004\u0001\u0004\u0003\u0004a\b\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0003\u0005f\b\u0005\u0001\u0005\u0001\u0005\u0003\u0005"+
		"j\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006o\b\u0006\u0001"+
		"\u0006\u0001\u0006\u0003\u0006s\b\u0006\u0001\u0007\u0004\u0007v\b\u0007"+
		"\u000b\u0007\f\u0007w\u0001\u0007\u0000\u0000\b\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0000\u0001\u0001\u0000\u000f\u0010\u0082\u0000\u0013\u0001"+
		"\u0000\u0000\u0000\u0002\u0015\u0001\u0000\u0000\u0000\u0004%\u0001\u0000"+
		"\u0000\u0000\u0006A\u0001\u0000\u0000\u0000\b`\u0001\u0000\u0000\u0000"+
		"\nb\u0001\u0000\u0000\u0000\fk\u0001\u0000\u0000\u0000\u000eu\u0001\u0000"+
		"\u0000\u0000\u0010\u0014\u0003\u0002\u0001\u0000\u0011\u0014\u0003\u0004"+
		"\u0002\u0000\u0012\u0014\u0003\u0006\u0003\u0000\u0013\u0010\u0001\u0000"+
		"\u0000\u0000\u0013\u0011\u0001\u0000\u0000\u0000\u0013\u0012\u0001\u0000"+
		"\u0000\u0000\u0014\u0001\u0001\u0000\u0000\u0000\u0015\u0016\u0005\u0006"+
		"\u0000\u0000\u0016\u0017\u0003\b\u0004\u0000\u0017\u0018\u0005\u0007\u0000"+
		"\u0000\u0018#\u0005\u000f\u0000\u0000\u0019\u001b\u0005\u000b\u0000\u0000"+
		"\u001a\u001c\u0003\f\u0006\u0000\u001b\u001a\u0001\u0000\u0000\u0000\u001b"+
		"\u001c\u0001\u0000\u0000\u0000\u001c \u0001\u0000\u0000\u0000\u001d\u001f"+
		"\u0003\n\u0005\u0000\u001e\u001d\u0001\u0000\u0000\u0000\u001f\"\u0001"+
		"\u0000\u0000\u0000 \u001e\u0001\u0000\u0000\u0000 !\u0001\u0000\u0000"+
		"\u0000!$\u0001\u0000\u0000\u0000\" \u0001\u0000\u0000\u0000#\u0019\u0001"+
		"\u0000\u0000\u0000#$\u0001\u0000\u0000\u0000$\u0003\u0001\u0000\u0000"+
		"\u0000%&\u0005\b\u0000\u0000&\'\u0005\t\u0000\u0000\'3\u0005\u000f\u0000"+
		"\u0000()\u0005\u0001\u0000\u0000).\u0003\u000e\u0007\u0000*+\u0005\u0003"+
		"\u0000\u0000+-\u0003\u000e\u0007\u0000,*\u0001\u0000\u0000\u0000-0\u0001"+
		"\u0000\u0000\u0000.,\u0001\u0000\u0000\u0000./\u0001\u0000\u0000\u0000"+
		"/1\u0001\u0000\u0000\u00000.\u0001\u0000\u0000\u000012\u0005\u0002\u0000"+
		"\u000024\u0001\u0000\u0000\u00003(\u0001\u0000\u0000\u000034\u0001\u0000"+
		"\u0000\u000045\u0001\u0000\u0000\u000056\u0005\n\u0000\u000067\u0005\u0001"+
		"\u0000\u00007<\u0003\u000e\u0007\u000089\u0005\u0003\u0000\u00009;\u0003"+
		"\u000e\u0007\u0000:8\u0001\u0000\u0000\u0000;>\u0001\u0000\u0000\u0000"+
		"<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000\u0000=?\u0001\u0000\u0000"+
		"\u0000><\u0001\u0000\u0000\u0000?@\u0005\u0002\u0000\u0000@\u0005\u0001"+
		"\u0000\u0000\u0000AB\u0005\b\u0000\u0000BC\u0005\t\u0000\u0000CI\u0005"+
		"\u000f\u0000\u0000DE\u0005\u0001\u0000\u0000EF\u0005\f\u0000\u0000FG\u0005"+
		"\u0003\u0000\u0000GH\u0005\r\u0000\u0000HJ\u0005\u0002\u0000\u0000ID\u0001"+
		"\u0000\u0000\u0000IJ\u0001\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000"+
		"KL\u0005\n\u0000\u0000LM\u0005\u0001\u0000\u0000MR\u0003\u000e\u0007\u0000"+
		"NO\u0005\u0003\u0000\u0000OQ\u0003\u000e\u0007\u0000PN\u0001\u0000\u0000"+
		"\u0000QT\u0001\u0000\u0000\u0000RP\u0001\u0000\u0000\u0000RS\u0001\u0000"+
		"\u0000\u0000SU\u0001\u0000\u0000\u0000TR\u0001\u0000\u0000\u0000UV\u0005"+
		"\u0002\u0000\u0000V\u0007\u0001\u0000\u0000\u0000W\\\u0005\u000f\u0000"+
		"\u0000XY\u0005\u0003\u0000\u0000Y[\u0005\u000f\u0000\u0000ZX\u0001\u0000"+
		"\u0000\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001"+
		"\u0000\u0000\u0000]a\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000\u0000"+
		"_a\u0005\u0004\u0000\u0000`W\u0001\u0000\u0000\u0000`_\u0001\u0000\u0000"+
		"\u0000a\t\u0001\u0000\u0000\u0000bc\u0003\u000e\u0007\u0000ce\u0005\u0005"+
		"\u0000\u0000df\u0005\u000e\u0000\u0000ed\u0001\u0000\u0000\u0000ef\u0001"+
		"\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000gi\u0003\u000e\u0007\u0000"+
		"hj\u0005\u000e\u0000\u0000ih\u0001\u0000\u0000\u0000ij\u0001\u0000\u0000"+
		"\u0000j\u000b\u0001\u0000\u0000\u0000kl\u0005\f\u0000\u0000ln\u0005\u0005"+
		"\u0000\u0000mo\u0005\u000e\u0000\u0000nm\u0001\u0000\u0000\u0000no\u0001"+
		"\u0000\u0000\u0000op\u0001\u0000\u0000\u0000pr\u0003\u000e\u0007\u0000"+
		"qs\u0005\u000e\u0000\u0000rq\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000"+
		"\u0000s\r\u0001\u0000\u0000\u0000tv\u0007\u0000\u0000\u0000ut\u0001\u0000"+
		"\u0000\u0000vw\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000wx\u0001"+
		"\u0000\u0000\u0000x\u000f\u0001\u0000\u0000\u0000\u0010\u0013\u001b #"+
		".3<IR\\`einrw";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}