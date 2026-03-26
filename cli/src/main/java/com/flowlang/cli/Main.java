package com.flowlang.cli;


import com.flowlang.engine.FlowEngine;
import com.flowlang.interpreter.FlowInterpreter;
import com.flowlang.parser.ParserService;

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

        FlowEngine engine = new FlowEngine(new ParserService(), new FlowInterpreter());
        engine.execute(code);
    }
}
