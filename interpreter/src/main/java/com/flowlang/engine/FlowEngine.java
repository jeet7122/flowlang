package com.flowlang.engine;

import com.flowlang.ast.Node;
import com.flowlang.interpreter.FlowInterpreter;
import com.flowlang.parser.ParserService;

public class FlowEngine {
    private final ParserService parserService;
    private final FlowInterpreter flowInterpreter;

    public FlowEngine(ParserService parserService, FlowInterpreter flowInterpreter) {
        this.parserService = parserService;
        this.flowInterpreter = flowInterpreter;
    }

    public void execute(String code){
        Node ast = parserService.parse(code);
        flowInterpreter.accept(ast);
    }
}
