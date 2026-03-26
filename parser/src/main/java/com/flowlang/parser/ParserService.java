package com.flowlang.parser;

import com.flowlang.ast.Node;
import com.flowlang.parser.FlowLangLexer;
import com.flowlang.parser.FlowLangParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

public class ParserService {

    public Node parse(String code){
        CharStream input = CharStreams.fromString(code);
        FlowLangLexer lexer = new FlowLangLexer(input);
        CommonTokenStream cts = new CommonTokenStream(lexer);
        FlowLangParser parser = new FlowLangParser(cts);

        ASTBuilder builder = new ASTBuilder();
        return builder.visit(parser.program());
    }
}
