package com.flowlang.cli;

import com.flowlang.ast.Node;
import com.flowlang.parser.ASTBuilder;
import com.flowlang.parser.FlowLangLexer;
import com.flowlang.parser.FlowLangParser;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;


public class Main {
    public static void main(String[] args) {

        String code = """
            route GET /hello {
              print "Hi"
              return "Done"
            }

            event user_created {
              print "User created"
            }
        """;

        CharStream input = CharStreams.fromString(code);
        FlowLangLexer lexer = new FlowLangLexer(input);

        CommonTokenStream tokens =  new CommonTokenStream(lexer);
        FlowLangParser parser = new FlowLangParser(tokens);
        ParseTree tree = parser.program();

        ASTBuilder builder = new ASTBuilder();
        Node ast = builder.visit(tree);
        TestVisitor visitor = new TestVisitor();
        ast.accept(visitor);
    }
}
