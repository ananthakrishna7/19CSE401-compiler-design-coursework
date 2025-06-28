// Generated from src/java.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class java extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		IF=1, ELSE=2, LPAREN=3, RPAREN=4, INT_T=5, WHILE=6, OP=7, ID=8, LBRACE=9, 
		RBRACE=10, INT=11, FUNC_DEF=12, FUNC_CALL=13, SEMICOLON=14, WHITESPACE=15, 
		FUNC_DOT=16;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"IF", "ELSE", "LPAREN", "RPAREN", "INT_T", "WHILE", "OP", "ID", "LBRACE", 
			"RBRACE", "INT", "FUNC_DEF", "FUNC_CALL", "SEMICOLON", "WHITESPACE", 
			"FUNC_DOT"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'if'", "'else'", "'('", "')'", "'int'", "'while'", null, null, 
			"'{'", "'}'", null, null, null, "';'", null, "'.'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "IF", "ELSE", "LPAREN", "RPAREN", "INT_T", "WHILE", "OP", "ID", 
			"LBRACE", "RBRACE", "INT", "FUNC_DEF", "FUNC_CALL", "SEMICOLON", "WHITESPACE", 
			"FUNC_DOT"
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


	public java(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "java.g4"; }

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
		"\u0004\u0000\u0010^\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002"+
		"\u000f\u0007\u000f\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0005\u0007<\b\u0007\n\u0007"+
		"\f\u0007?\t\u0007\u0001\b\u0001\b\u0001\t\u0001\t\u0001\n\u0004\nF\b\n"+
		"\u000b\n\f\nG\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\u000e"+
		"\u0004\u000eW\b\u000e\u000b\u000e\f\u000eX\u0001\u000e\u0001\u000e\u0001"+
		"\u000f\u0001\u000f\u0000\u0000\u0010\u0001\u0001\u0003\u0002\u0005\u0003"+
		"\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n\u0015"+
		"\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010\u0001\u0000"+
		"\u0005\u0003\u0000*+//<>\u0003\u0000AZ__az\u0004\u000009AZ__az\u0001\u0000"+
		"09\u0003\u0000\t\n\r\r  `\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003"+
		"\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007"+
		"\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001"+
		"\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000"+
		"\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000"+
		"\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000"+
		"\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000"+
		"\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000"+
		"\u0000\u0000\u0001!\u0001\u0000\u0000\u0000\u0003$\u0001\u0000\u0000\u0000"+
		"\u0005)\u0001\u0000\u0000\u0000\u0007+\u0001\u0000\u0000\u0000\t-\u0001"+
		"\u0000\u0000\u0000\u000b1\u0001\u0000\u0000\u0000\r7\u0001\u0000\u0000"+
		"\u0000\u000f9\u0001\u0000\u0000\u0000\u0011@\u0001\u0000\u0000\u0000\u0013"+
		"B\u0001\u0000\u0000\u0000\u0015E\u0001\u0000\u0000\u0000\u0017I\u0001"+
		"\u0000\u0000\u0000\u0019O\u0001\u0000\u0000\u0000\u001bS\u0001\u0000\u0000"+
		"\u0000\u001dV\u0001\u0000\u0000\u0000\u001f\\\u0001\u0000\u0000\u0000"+
		"!\"\u0005i\u0000\u0000\"#\u0005f\u0000\u0000#\u0002\u0001\u0000\u0000"+
		"\u0000$%\u0005e\u0000\u0000%&\u0005l\u0000\u0000&\'\u0005s\u0000\u0000"+
		"\'(\u0005e\u0000\u0000(\u0004\u0001\u0000\u0000\u0000)*\u0005(\u0000\u0000"+
		"*\u0006\u0001\u0000\u0000\u0000+,\u0005)\u0000\u0000,\b\u0001\u0000\u0000"+
		"\u0000-.\u0005i\u0000\u0000./\u0005n\u0000\u0000/0\u0005t\u0000\u0000"+
		"0\n\u0001\u0000\u0000\u000012\u0005w\u0000\u000023\u0005h\u0000\u0000"+
		"34\u0005i\u0000\u000045\u0005l\u0000\u000056\u0005e\u0000\u00006\f\u0001"+
		"\u0000\u0000\u000078\u0007\u0000\u0000\u00008\u000e\u0001\u0000\u0000"+
		"\u00009=\u0007\u0001\u0000\u0000:<\u0007\u0002\u0000\u0000;:\u0001\u0000"+
		"\u0000\u0000<?\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000=>\u0001"+
		"\u0000\u0000\u0000>\u0010\u0001\u0000\u0000\u0000?=\u0001\u0000\u0000"+
		"\u0000@A\u0005{\u0000\u0000A\u0012\u0001\u0000\u0000\u0000BC\u0005}\u0000"+
		"\u0000C\u0014\u0001\u0000\u0000\u0000DF\u0007\u0003\u0000\u0000ED\u0001"+
		"\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000"+
		"GH\u0001\u0000\u0000\u0000H\u0016\u0001\u0000\u0000\u0000IJ\u0003\u000f"+
		"\u0007\u0000JK\u0003\u0005\u0002\u0000KL\u0003\u0007\u0003\u0000LM\u0003"+
		"\u0011\b\u0000MN\u0003\u0013\t\u0000N\u0018\u0001\u0000\u0000\u0000OP"+
		"\u0003\u000f\u0007\u0000PQ\u0003\u0005\u0002\u0000QR\u0003\u0007\u0003"+
		"\u0000R\u001a\u0001\u0000\u0000\u0000ST\u0005;\u0000\u0000T\u001c\u0001"+
		"\u0000\u0000\u0000UW\u0007\u0004\u0000\u0000VU\u0001\u0000\u0000\u0000"+
		"WX\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000XY\u0001\u0000\u0000"+
		"\u0000YZ\u0001\u0000\u0000\u0000Z[\u0006\u000e\u0000\u0000[\u001e\u0001"+
		"\u0000\u0000\u0000\\]\u0005.\u0000\u0000] \u0001\u0000\u0000\u0000\u0004"+
		"\u0000=GX\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}