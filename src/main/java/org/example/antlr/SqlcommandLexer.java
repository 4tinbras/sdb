// Generated from Sqlcommand.g4 by ANTLR 4.13.2

package org.example.antlr;

import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.ATN;
import org.antlr.v4.runtime.atn.ATNDeserializer;
import org.antlr.v4.runtime.atn.LexerATNSimulator;
import org.antlr.v4.runtime.atn.PredictionContextCache;
import org.antlr.v4.runtime.dfa.DFA;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class SqlcommandLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, LIST_SEP=3, SELECT_ALL=4, EQUALS_SIGN=5, SELECT=6, FROM=7, 
		INSERT=8, INTO=9, VALUES=10, WHERE=11, KEY_ID=12, VALUE_ID=13, SINGLE_QUOTE=14, 
		WORD=15, NUMBER=16, TABULATOR=17, WHITESPACE=18, NEWLINE=19;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "LIST_SEP", "SELECT_ALL", "EQUALS_SIGN", "SELECT", "FROM", 
			"INSERT", "INTO", "VALUES", "WHERE", "KEY_ID", "VALUE_ID", "SINGLE_QUOTE", 
			"WORD", "NUMBER", "TABULATOR", "WHITESPACE", "NEWLINE"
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


	public SqlcommandLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "Sqlcommand.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0013\u0081\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0004\u000ee\b\u000e\u000b\u000e\f\u000ef\u0001\u000f\u0004\u000fj\b"+
		"\u000f\u000b\u000f\f\u000fk\u0001\u0010\u0004\u0010o\b\u0010\u000b\u0010"+
		"\f\u0010p\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0001\u0012\u0003\u0012{\b\u0012\u0001\u0012"+
		"\u0003\u0012~\b\u0012\u0001\u0012\u0001\u0012\u0000\u0000\u0013\u0001"+
		"\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007"+
		"\u000f\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d"+
		"\u000f\u001f\u0010!\u0011#\u0012%\u0013\u0001\u0000\u0006\u0001\u0000"+
		",,\u0001\u0000**\u0001\u0000==\u0002\u0000AZaz\u0001\u000019\u0001\u0000"+
		"\t\t\u0085\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000"+
		"\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000"+
		"\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000"+
		"\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000"+
		"\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000"+
		"\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000"+
		"\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000"+
		"\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000"+
		"\u0000!\u0001\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000%"+
		"\u0001\u0000\u0000\u0000\u0001\'\u0001\u0000\u0000\u0000\u0003)\u0001"+
		"\u0000\u0000\u0000\u0005+\u0001\u0000\u0000\u0000\u0007-\u0001\u0000\u0000"+
		"\u0000\t/\u0001\u0000\u0000\u0000\u000b1\u0001\u0000\u0000\u0000\r8\u0001"+
		"\u0000\u0000\u0000\u000f=\u0001\u0000\u0000\u0000\u0011D\u0001\u0000\u0000"+
		"\u0000\u0013I\u0001\u0000\u0000\u0000\u0015P\u0001\u0000\u0000\u0000\u0017"+
		"V\u0001\u0000\u0000\u0000\u0019Z\u0001\u0000\u0000\u0000\u001ba\u0001"+
		"\u0000\u0000\u0000\u001dd\u0001\u0000\u0000\u0000\u001fi\u0001\u0000\u0000"+
		"\u0000!n\u0001\u0000\u0000\u0000#t\u0001\u0000\u0000\u0000%}\u0001\u0000"+
		"\u0000\u0000\'(\u0005(\u0000\u0000(\u0002\u0001\u0000\u0000\u0000)*\u0005"+
		")\u0000\u0000*\u0004\u0001\u0000\u0000\u0000+,\u0007\u0000\u0000\u0000"+
		",\u0006\u0001\u0000\u0000\u0000-.\u0007\u0001\u0000\u0000.\b\u0001\u0000"+
		"\u0000\u0000/0\u0007\u0002\u0000\u00000\n\u0001\u0000\u0000\u000012\u0005"+
		"S\u0000\u000023\u0005E\u0000\u000034\u0005L\u0000\u000045\u0005E\u0000"+
		"\u000056\u0005C\u0000\u000067\u0005T\u0000\u00007\f\u0001\u0000\u0000"+
		"\u000089\u0005F\u0000\u00009:\u0005R\u0000\u0000:;\u0005O\u0000\u0000"+
		";<\u0005M\u0000\u0000<\u000e\u0001\u0000\u0000\u0000=>\u0005I\u0000\u0000"+
		">?\u0005N\u0000\u0000?@\u0005S\u0000\u0000@A\u0005E\u0000\u0000AB\u0005"+
		"R\u0000\u0000BC\u0005T\u0000\u0000C\u0010\u0001\u0000\u0000\u0000DE\u0005"+
		"I\u0000\u0000EF\u0005N\u0000\u0000FG\u0005T\u0000\u0000GH\u0005O\u0000"+
		"\u0000H\u0012\u0001\u0000\u0000\u0000IJ\u0005V\u0000\u0000JK\u0005A\u0000"+
		"\u0000KL\u0005L\u0000\u0000LM\u0005U\u0000\u0000MN\u0005E\u0000\u0000"+
		"NO\u0005S\u0000\u0000O\u0014\u0001\u0000\u0000\u0000PQ\u0005W\u0000\u0000"+
		"QR\u0005H\u0000\u0000RS\u0005E\u0000\u0000ST\u0005R\u0000\u0000TU\u0005"+
		"E\u0000\u0000U\u0016\u0001\u0000\u0000\u0000VW\u0005_\u0000\u0000WX\u0005"+
		"I\u0000\u0000XY\u0005D\u0000\u0000Y\u0018\u0001\u0000\u0000\u0000Z[\u0005"+
		"_\u0000\u0000[\\\u0005V\u0000\u0000\\]\u0005A\u0000\u0000]^\u0005L\u0000"+
		"\u0000^_\u0005U\u0000\u0000_`\u0005E\u0000\u0000`\u001a\u0001\u0000\u0000"+
		"\u0000ab\u0005\'\u0000\u0000b\u001c\u0001\u0000\u0000\u0000ce\u0007\u0003"+
		"\u0000\u0000dc\u0001\u0000\u0000\u0000ef\u0001\u0000\u0000\u0000fd\u0001"+
		"\u0000\u0000\u0000fg\u0001\u0000\u0000\u0000g\u001e\u0001\u0000\u0000"+
		"\u0000hj\u0007\u0004\u0000\u0000ih\u0001\u0000\u0000\u0000jk\u0001\u0000"+
		"\u0000\u0000ki\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000l \u0001"+
		"\u0000\u0000\u0000mo\u0007\u0005\u0000\u0000nm\u0001\u0000\u0000\u0000"+
		"op\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000pq\u0001\u0000\u0000"+
		"\u0000qr\u0001\u0000\u0000\u0000rs\u0006\u0010\u0000\u0000s\"\u0001\u0000"+
		"\u0000\u0000tu\u0005 \u0000\u0000uv\u0001\u0000\u0000\u0000vw\u0006\u0011"+
		"\u0000\u0000w$\u0001\u0000\u0000\u0000xz\u0005\r\u0000\u0000y{\u0005\n"+
		"\u0000\u0000zy\u0001\u0000\u0000\u0000z{\u0001\u0000\u0000\u0000{~\u0001"+
		"\u0000\u0000\u0000|~\u0005\n\u0000\u0000}x\u0001\u0000\u0000\u0000}|\u0001"+
		"\u0000\u0000\u0000~\u007f\u0001\u0000\u0000\u0000\u007f\u0080\u0006\u0012"+
		"\u0001\u0000\u0080&\u0001\u0000\u0000\u0000\u0006\u0000fkpz}\u0002\u0006"+
		"\u0000\u0000\u0000\u0001\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}