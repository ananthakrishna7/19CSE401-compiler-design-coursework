// Generated from src/amrita.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class amrita extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CAMPUS=1, STREAM=2, YEARS=3, DEPT=4, YEAR=5, ROLL=6;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"CAMPUS", "STREAM", "YEARS", "DEPT", "YEAR", "ROLL"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CAMPUS", "STREAM", "YEARS", "DEPT", "YEAR", "ROLL"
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


	public amrita(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "amrita.g4"; }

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
		"\u0004\u0000\u0006;\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0003\u0000\u0018\b\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001 \b\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u00033\b\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0000\u0000\u0006\u0001\u0001\u0003\u0002\u0005\u0003\u0007"+
		"\u0004\t\u0005\u000b\u0006\u0001\u0000\u0000B\u0000\u0001\u0001\u0000"+
		"\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000"+
		"\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000"+
		"\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0001\u0017\u0001\u0000\u0000"+
		"\u0000\u0003\u001f\u0001\u0000\u0000\u0000\u0005#\u0001\u0000\u0000\u0000"+
		"\u00072\u0001\u0000\u0000\u0000\t4\u0001\u0000\u0000\u0000\u000b7\u0001"+
		"\u0000\u0000\u0000\r\u000e\u0005c\u0000\u0000\u000e\u0018\u0005b\u0000"+
		"\u0000\u000f\u0010\u0005a\u0000\u0000\u0010\u0018\u0005m\u0000\u0000\u0011"+
		"\u0012\u0005a\u0000\u0000\u0012\u0018\u0005v\u0000\u0000\u0013\u0014\u0005"+
		"b\u0000\u0000\u0014\u0018\u0005l\u0000\u0000\u0015\u0016\u0005c\u0000"+
		"\u0000\u0016\u0018\u0005h\u0000\u0000\u0017\r\u0001\u0000\u0000\u0000"+
		"\u0017\u000f\u0001\u0000\u0000\u0000\u0017\u0011\u0001\u0000\u0000\u0000"+
		"\u0017\u0013\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000"+
		"\u0018\u0019\u0001\u0000\u0000\u0000\u0019\u001a\u0005.\u0000\u0000\u001a"+
		"\u0002\u0001\u0000\u0000\u0000\u001b\u001c\u0005e\u0000\u0000\u001c \u0005"+
		"n\u0000\u0000\u001d\u001e\u0005p\u0000\u0000\u001e \u0005s\u0000\u0000"+
		"\u001f\u001b\u0001\u0000\u0000\u0000\u001f\u001d\u0001\u0000\u0000\u0000"+
		" !\u0001\u0000\u0000\u0000!\"\u0005.\u0000\u0000\"\u0004\u0001\u0000\u0000"+
		"\u0000#$\u0005u\u0000\u0000$%\u000235\u0000%\u0006\u0001\u0000\u0000\u0000"+
		"&\'\u0005c\u0000\u0000\'(\u0005s\u0000\u0000(3\u0005e\u0000\u0000)*\u0005"+
		"e\u0000\u0000*+\u0005e\u0000\u0000+3\u0005e\u0000\u0000,-\u0005e\u0000"+
		"\u0000-.\u0005c\u0000\u0000.3\u0005e\u0000\u0000/0\u0005m\u0000\u0000"+
		"01\u0005e\u0000\u000013\u0005e\u0000\u00002&\u0001\u0000\u0000\u00002"+
		")\u0001\u0000\u0000\u00002,\u0001\u0000\u0000\u00002/\u0001\u0000\u0000"+
		"\u00003\b\u0001\u0000\u0000\u000045\u00052\u0000\u000056\u000205\u0000"+
		"6\n\u0001\u0000\u0000\u000078\u000208\u000089\u000209\u00009:\u000209"+
		"\u0000:\f\u0001\u0000\u0000\u0000\u0004\u0000\u0017\u001f2\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}