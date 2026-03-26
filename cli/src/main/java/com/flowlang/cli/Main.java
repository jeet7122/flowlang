package com.flowlang.cli;


import com.flowlang.engine.FlowEngine;
import com.flowlang.interpreter.ExecutionContext;
import com.flowlang.interpreter.FlowInterpreter;
import com.flowlang.parser.ParserService;

public class Main {
    public static void main(String[] args) {

        String code = """
            route GET /hello {
              let x = "Hi"
              print x
              return "Done"
            }

            event user_created {
              print "User created"
            }
        """;

        FlowEngine engine = new FlowEngine(new ParserService(), new FlowInterpreter(new ExecutionContext()));
        engine.execute(code);
    }
}
