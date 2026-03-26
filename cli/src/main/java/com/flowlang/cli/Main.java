package com.flowlang.cli;


import com.flowlang.engine.FlowEngine;
import com.flowlang.interpreter.ExecutionContext;
import com.flowlang.interpreter.FlowInterpreter;
import com.flowlang.parser.ParserService;

public class Main {
    public static void main(String[] args) {

        String code = """
            let name = "Jeet"
            print name     
            route GET /hello {
            let msg = "Hi"
            return msg
         }
        """;

        FlowEngine engine = new FlowEngine(new ParserService(), new FlowInterpreter(new ExecutionContext()));
        engine.execute(code);
    }
}
