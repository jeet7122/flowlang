package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class PrintNode extends Node{

    private final ExpressionNode message;

    public PrintNode(ExpressionNode message) {
        this.message = message;
    }

    public ExpressionNode getMessage() {
        return message;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
