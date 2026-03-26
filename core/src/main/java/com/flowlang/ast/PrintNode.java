package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class PrintNode extends Node{

    private final String message;

    public PrintNode(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
