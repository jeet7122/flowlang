// Generated from FlowLang.g4 by ANTLR 4.13.1

    package com.flowlang.parser;

import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class FlowLangLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		T__0=1, T__1=2, T__2=3, PRINT=4, RETURN=5, ROUTE=6, EVENT=7, LET=8, METHOD=9, 
		PATH=10, IDENTIFIER=11, STRING=12, WS=13;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "T__2", "PRINT", "RETURN", "ROUTE", "EVENT", "LET", "METHOD", 
			"PATH", "IDENTIFIER", "STRING", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'{'", "'}'", "'='", "'print'", "'return'", "'route'", "'event'", 
			"'let'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, null, "PRINT", "RETURN", "ROUTE", "EVENT", "LET", "METHOD", 
			"PATH", "IDENTIFIER", "STRING", "WS"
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


	public FlowLangLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "FlowLang.g4"; }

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
		"\u0004\u0000\rn\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0001\u0000\u0001\u0000\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0003\bO\b\b\u0001\t\u0001\t\u0005\tS\b\t\n\t\f\tV\t\t\u0001\n\u0001"+
		"\n\u0005\nZ\b\n\n\n\f\n]\t\n\u0001\u000b\u0001\u000b\u0005\u000ba\b\u000b"+
		"\n\u000b\f\u000bd\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0004\fi\b\f"+
		"\u000b\f\f\fj\u0001\f\u0001\f\u0000\u0000\r\u0001\u0001\u0003\u0002\u0005"+
		"\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011\t\u0013\n"+
		"\u0015\u000b\u0017\f\u0019\r\u0001\u0000\u0005\u0004\u0000/9AZ__az\u0003"+
		"\u0000AZ__az\u0004\u000009AZ__az\u0003\u0000\n\n\r\r\"\"\u0003\u0000\t"+
		"\n\r\r  t\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000"+
		"\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000"+
		"\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000"+
		"\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000"+
		"\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000"+
		"\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000"+
		"\u0000\u0019\u0001\u0000\u0000\u0000\u0001\u001b\u0001\u0000\u0000\u0000"+
		"\u0003\u001d\u0001\u0000\u0000\u0000\u0005\u001f\u0001\u0000\u0000\u0000"+
		"\u0007!\u0001\u0000\u0000\u0000\t\'\u0001\u0000\u0000\u0000\u000b.\u0001"+
		"\u0000\u0000\u0000\r4\u0001\u0000\u0000\u0000\u000f:\u0001\u0000\u0000"+
		"\u0000\u0011N\u0001\u0000\u0000\u0000\u0013P\u0001\u0000\u0000\u0000\u0015"+
		"W\u0001\u0000\u0000\u0000\u0017^\u0001\u0000\u0000\u0000\u0019h\u0001"+
		"\u0000\u0000\u0000\u001b\u001c\u0005{\u0000\u0000\u001c\u0002\u0001\u0000"+
		"\u0000\u0000\u001d\u001e\u0005}\u0000\u0000\u001e\u0004\u0001\u0000\u0000"+
		"\u0000\u001f \u0005=\u0000\u0000 \u0006\u0001\u0000\u0000\u0000!\"\u0005"+
		"p\u0000\u0000\"#\u0005r\u0000\u0000#$\u0005i\u0000\u0000$%\u0005n\u0000"+
		"\u0000%&\u0005t\u0000\u0000&\b\u0001\u0000\u0000\u0000\'(\u0005r\u0000"+
		"\u0000()\u0005e\u0000\u0000)*\u0005t\u0000\u0000*+\u0005u\u0000\u0000"+
		"+,\u0005r\u0000\u0000,-\u0005n\u0000\u0000-\n\u0001\u0000\u0000\u0000"+
		"./\u0005r\u0000\u0000/0\u0005o\u0000\u000001\u0005u\u0000\u000012\u0005"+
		"t\u0000\u000023\u0005e\u0000\u00003\f\u0001\u0000\u0000\u000045\u0005"+
		"e\u0000\u000056\u0005v\u0000\u000067\u0005e\u0000\u000078\u0005n\u0000"+
		"\u000089\u0005t\u0000\u00009\u000e\u0001\u0000\u0000\u0000:;\u0005l\u0000"+
		"\u0000;<\u0005e\u0000\u0000<=\u0005t\u0000\u0000=\u0010\u0001\u0000\u0000"+
		"\u0000>?\u0005G\u0000\u0000?@\u0005E\u0000\u0000@O\u0005T\u0000\u0000"+
		"AB\u0005P\u0000\u0000BC\u0005O\u0000\u0000CD\u0005S\u0000\u0000DO\u0005"+
		"T\u0000\u0000EF\u0005P\u0000\u0000FG\u0005U\u0000\u0000GO\u0005T\u0000"+
		"\u0000HI\u0005D\u0000\u0000IJ\u0005E\u0000\u0000JK\u0005L\u0000\u0000"+
		"KL\u0005E\u0000\u0000LM\u0005T\u0000\u0000MO\u0005E\u0000\u0000N>\u0001"+
		"\u0000\u0000\u0000NA\u0001\u0000\u0000\u0000NE\u0001\u0000\u0000\u0000"+
		"NH\u0001\u0000\u0000\u0000O\u0012\u0001\u0000\u0000\u0000PT\u0005/\u0000"+
		"\u0000QS\u0007\u0000\u0000\u0000RQ\u0001\u0000\u0000\u0000SV\u0001\u0000"+
		"\u0000\u0000TR\u0001\u0000\u0000\u0000TU\u0001\u0000\u0000\u0000U\u0014"+
		"\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000W[\u0007\u0001\u0000"+
		"\u0000XZ\u0007\u0002\u0000\u0000YX\u0001\u0000\u0000\u0000Z]\u0001\u0000"+
		"\u0000\u0000[Y\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000\\\u0016"+
		"\u0001\u0000\u0000\u0000][\u0001\u0000\u0000\u0000^b\u0005\"\u0000\u0000"+
		"_a\b\u0003\u0000\u0000`_\u0001\u0000\u0000\u0000ad\u0001\u0000\u0000\u0000"+
		"b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000ce\u0001\u0000\u0000"+
		"\u0000db\u0001\u0000\u0000\u0000ef\u0005\"\u0000\u0000f\u0018\u0001\u0000"+
		"\u0000\u0000gi\u0007\u0004\u0000\u0000hg\u0001\u0000\u0000\u0000ij\u0001"+
		"\u0000\u0000\u0000jh\u0001\u0000\u0000\u0000jk\u0001\u0000\u0000\u0000"+
		"kl\u0001\u0000\u0000\u0000lm\u0006\f\u0000\u0000m\u001a\u0001\u0000\u0000"+
		"\u0000\u0006\u0000NT[bj\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}