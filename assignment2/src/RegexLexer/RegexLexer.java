// Generated from src/RegexLexer/RegexLexer.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class RegexLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		AADHAR=1, ROLLNO=2, PAN=3, EMAIL=4, WS=5, PHONE=6;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"AADHAR", "ROLLNO", "PAN", "EMAIL", "WS", "PHONE"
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
			null, "AADHAR", "ROLLNO", "PAN", "EMAIL", "WS", "PHONE"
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


	public RegexLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "RegexLexer.g4"; }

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
		"\u0004\u0000\u0006w\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001%\b\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001,\b\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0003\u0001=\b\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0005\u0003"+
		"R\b\u0003\n\u0003\f\u0003U\t\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0005\u0003Z\b\u0003\n\u0003\f\u0003]\t\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005k\b\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0000\u0000"+
		"\u0006\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006"+
		"\u0001\u0000\u0007\u0001\u0000AZ\u0001\u000009\u0003\u000009AZaz\u0005"+
		"\u0000  ..09AZaz\u0003\u0000  AZaz\u0003\u0000\t\n\r\r  \u0001\u00001"+
		"9\u0081\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000"+
		"\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000"+
		"\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000"+
		"\u0001\r\u0001\u0000\u0000\u0000\u0003$\u0001\u0000\u0000\u0000\u0005"+
		"D\u0001\u0000\u0000\u0000\u0007O\u0001\u0000\u0000\u0000\tc\u0001\u0000"+
		"\u0000\u0000\u000bj\u0001\u0000\u0000\u0000\r\u000e\u000219\u0000\u000e"+
		"\u000f\u000209\u0000\u000f\u0010\u000209\u0000\u0010\u0011\u000209\u0000"+
		"\u0011\u0012\u000209\u0000\u0012\u0013\u000209\u0000\u0013\u0014\u0002"+
		"09\u0000\u0014\u0015\u000209\u0000\u0015\u0016\u000209\u0000\u0016\u0017"+
		"\u000209\u0000\u0017\u0018\u000209\u0000\u0018\u0019\u000209\u0000\u0019"+
		"\u0002\u0001\u0000\u0000\u0000\u001a\u001b\u0005c\u0000\u0000\u001b%\u0005"+
		"b\u0000\u0000\u001c\u001d\u0005a\u0000\u0000\u001d%\u0005m\u0000\u0000"+
		"\u001e\u001f\u0005a\u0000\u0000\u001f%\u0005v\u0000\u0000 !\u0005b\u0000"+
		"\u0000!%\u0005l\u0000\u0000\"#\u0005c\u0000\u0000#%\u0005h\u0000\u0000"+
		"$\u001a\u0001\u0000\u0000\u0000$\u001c\u0001\u0000\u0000\u0000$\u001e"+
		"\u0001\u0000\u0000\u0000$ \u0001\u0000\u0000\u0000$\"\u0001\u0000\u0000"+
		"\u0000%&\u0001\u0000\u0000\u0000&+\u0005.\u0000\u0000\'(\u0005e\u0000"+
		"\u0000(,\u0005n\u0000\u0000)*\u0005p\u0000\u0000*,\u0005s\u0000\u0000"+
		"+\'\u0001\u0000\u0000\u0000+)\u0001\u0000\u0000\u0000,-\u0001\u0000\u0000"+
		"\u0000-.\u0005.\u0000\u0000./\u0005u\u0000\u0000/<\u000215\u000001\u0005"+
		"c\u0000\u000012\u0005s\u0000\u00002=\u0005e\u0000\u000034\u0005e\u0000"+
		"\u000045\u0005e\u0000\u00005=\u0005e\u0000\u000067\u0005e\u0000\u0000"+
		"78\u0005c\u0000\u00008=\u0005e\u0000\u00009:\u0005m\u0000\u0000:;\u0005"+
		"e\u0000\u0000;=\u0005e\u0000\u0000<0\u0001\u0000\u0000\u0000<3\u0001\u0000"+
		"\u0000\u0000<6\u0001\u0000\u0000\u0000<9\u0001\u0000\u0000\u0000=>\u0001"+
		"\u0000\u0000\u0000>?\u000209\u0000?@\u000209\u0000@A\u000209\u0000AB\u0002"+
		"09\u0000BC\u000209\u0000C\u0004\u0001\u0000\u0000\u0000DE\u0007\u0000"+
		"\u0000\u0000EF\u0007\u0000\u0000\u0000FG\u0007\u0000\u0000\u0000GH\u0007"+
		"\u0000\u0000\u0000HI\u0007\u0000\u0000\u0000IJ\u0007\u0001\u0000\u0000"+
		"JK\u0007\u0001\u0000\u0000KL\u0007\u0001\u0000\u0000LM\u0007\u0001\u0000"+
		"\u0000MN\u0007\u0000\u0000\u0000N\u0006\u0001\u0000\u0000\u0000OS\u0007"+
		"\u0002\u0000\u0000PR\u0007\u0003\u0000\u0000QP\u0001\u0000\u0000\u0000"+
		"RU\u0001\u0000\u0000\u0000SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000"+
		"\u0000TV\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000VW\u0005@\u0000"+
		"\u0000W[\u0007\u0004\u0000\u0000XZ\u0007\u0004\u0000\u0000YX\u0001\u0000"+
		"\u0000\u0000Z]\u0001\u0000\u0000\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001"+
		"\u0000\u0000\u0000\\^\u0001\u0000\u0000\u0000][\u0001\u0000\u0000\u0000"+
		"^_\u0005.\u0000\u0000_`\u0005c\u0000\u0000`a\u0005o\u0000\u0000ab\u0005"+
		"m\u0000\u0000b\b\u0001\u0000\u0000\u0000cd\u0007\u0005\u0000\u0000de\u0001"+
		"\u0000\u0000\u0000ef\u0006\u0004\u0000\u0000f\n\u0001\u0000\u0000\u0000"+
		"gh\u0005+\u0000\u0000hi\u00059\u0000\u0000ik\u00051\u0000\u0000jg\u0001"+
		"\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000kl\u0001\u0000\u0000\u0000"+
		"lm\u0007\u0006\u0000\u0000mn\u0007\u0001\u0000\u0000no\u0007\u0001\u0000"+
		"\u0000op\u0007\u0001\u0000\u0000pq\u0007\u0001\u0000\u0000qr\u0007\u0001"+
		"\u0000\u0000rs\u0007\u0001\u0000\u0000st\u0007\u0001\u0000\u0000tu\u0007"+
		"\u0001\u0000\u0000uv\u0007\u0001\u0000\u0000v\f\u0001\u0000\u0000\u0000"+
		"\u0007\u0000$+<S[j\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}