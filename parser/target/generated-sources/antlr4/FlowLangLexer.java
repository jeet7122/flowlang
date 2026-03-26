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
		T__0=1, T__1=2, PRINT=3, RETURN=4, ROUTE=5, EVENT=6, METHOD=7, PATH=8, 
		IDENTIFIER=9, STRING=10, WS=11;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"T__0", "T__1", "PRINT", "RETURN", "ROUTE", "EVENT", "METHOD", "PATH", 
			"IDENTIFIER", "STRING", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'{'", "'}'", "'print'", "'return'", "'route'", "'event'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, null, null, "PRINT", "RETURN", "ROUTE", "EVENT", "METHOD", "PATH", 
			"IDENTIFIER", "STRING", "WS"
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
		"\u0004\u0000\u000bd\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0001\u0000"+
		"\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0003\u0006E\b\u0006\u0001\u0007\u0001\u0007"+
		"\u0005\u0007I\b\u0007\n\u0007\f\u0007L\t\u0007\u0001\b\u0001\b\u0005\b"+
		"P\b\b\n\b\f\bS\t\b\u0001\t\u0001\t\u0005\tW\b\t\n\t\f\tZ\t\t\u0001\t\u0001"+
		"\t\u0001\n\u0004\n_\b\n\u000b\n\f\n`\u0001\n\u0001\n\u0000\u0000\u000b"+
		"\u0001\u0001\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r"+
		"\u0007\u000f\b\u0011\t\u0013\n\u0015\u000b\u0001\u0000\u0005\u0004\u0000"+
		"/9AZ__az\u0003\u0000AZ__az\u0004\u000009AZ__az\u0003\u0000\n\n\r\r\"\""+
		"\u0003\u0000\t\n\r\r  j\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003"+
		"\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007"+
		"\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001"+
		"\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000"+
		"\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000"+
		"\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0001\u0017\u0001\u0000"+
		"\u0000\u0000\u0003\u0019\u0001\u0000\u0000\u0000\u0005\u001b\u0001\u0000"+
		"\u0000\u0000\u0007!\u0001\u0000\u0000\u0000\t(\u0001\u0000\u0000\u0000"+
		"\u000b.\u0001\u0000\u0000\u0000\rD\u0001\u0000\u0000\u0000\u000fF\u0001"+
		"\u0000\u0000\u0000\u0011M\u0001\u0000\u0000\u0000\u0013T\u0001\u0000\u0000"+
		"\u0000\u0015^\u0001\u0000\u0000\u0000\u0017\u0018\u0005{\u0000\u0000\u0018"+
		"\u0002\u0001\u0000\u0000\u0000\u0019\u001a\u0005}\u0000\u0000\u001a\u0004"+
		"\u0001\u0000\u0000\u0000\u001b\u001c\u0005p\u0000\u0000\u001c\u001d\u0005"+
		"r\u0000\u0000\u001d\u001e\u0005i\u0000\u0000\u001e\u001f\u0005n\u0000"+
		"\u0000\u001f \u0005t\u0000\u0000 \u0006\u0001\u0000\u0000\u0000!\"\u0005"+
		"r\u0000\u0000\"#\u0005e\u0000\u0000#$\u0005t\u0000\u0000$%\u0005u\u0000"+
		"\u0000%&\u0005r\u0000\u0000&\'\u0005n\u0000\u0000\'\b\u0001\u0000\u0000"+
		"\u0000()\u0005r\u0000\u0000)*\u0005o\u0000\u0000*+\u0005u\u0000\u0000"+
		"+,\u0005t\u0000\u0000,-\u0005e\u0000\u0000-\n\u0001\u0000\u0000\u0000"+
		"./\u0005e\u0000\u0000/0\u0005v\u0000\u000001\u0005e\u0000\u000012\u0005"+
		"n\u0000\u000023\u0005t\u0000\u00003\f\u0001\u0000\u0000\u000045\u0005"+
		"G\u0000\u000056\u0005E\u0000\u00006E\u0005T\u0000\u000078\u0005P\u0000"+
		"\u000089\u0005O\u0000\u00009:\u0005S\u0000\u0000:E\u0005T\u0000\u0000"+
		";<\u0005P\u0000\u0000<=\u0005U\u0000\u0000=E\u0005T\u0000\u0000>?\u0005"+
		"D\u0000\u0000?@\u0005E\u0000\u0000@A\u0005L\u0000\u0000AB\u0005E\u0000"+
		"\u0000BC\u0005T\u0000\u0000CE\u0005E\u0000\u0000D4\u0001\u0000\u0000\u0000"+
		"D7\u0001\u0000\u0000\u0000D;\u0001\u0000\u0000\u0000D>\u0001\u0000\u0000"+
		"\u0000E\u000e\u0001\u0000\u0000\u0000FJ\u0005/\u0000\u0000GI\u0007\u0000"+
		"\u0000\u0000HG\u0001\u0000\u0000\u0000IL\u0001\u0000\u0000\u0000JH\u0001"+
		"\u0000\u0000\u0000JK\u0001\u0000\u0000\u0000K\u0010\u0001\u0000\u0000"+
		"\u0000LJ\u0001\u0000\u0000\u0000MQ\u0007\u0001\u0000\u0000NP\u0007\u0002"+
		"\u0000\u0000ON\u0001\u0000\u0000\u0000PS\u0001\u0000\u0000\u0000QO\u0001"+
		"\u0000\u0000\u0000QR\u0001\u0000\u0000\u0000R\u0012\u0001\u0000\u0000"+
		"\u0000SQ\u0001\u0000\u0000\u0000TX\u0005\"\u0000\u0000UW\b\u0003\u0000"+
		"\u0000VU\u0001\u0000\u0000\u0000WZ\u0001\u0000\u0000\u0000XV\u0001\u0000"+
		"\u0000\u0000XY\u0001\u0000\u0000\u0000Y[\u0001\u0000\u0000\u0000ZX\u0001"+
		"\u0000\u0000\u0000[\\\u0005\"\u0000\u0000\\\u0014\u0001\u0000\u0000\u0000"+
		"]_\u0007\u0004\u0000\u0000^]\u0001\u0000\u0000\u0000_`\u0001\u0000\u0000"+
		"\u0000`^\u0001\u0000\u0000\u0000`a\u0001\u0000\u0000\u0000ab\u0001\u0000"+
		"\u0000\u0000bc\u0006\n\u0000\u0000c\u0016\u0001\u0000\u0000\u0000\u0006"+
		"\u0000DJQX`\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}