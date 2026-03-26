package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class ReturnNode extends Node{

    private final ExpressionNode value;

    public ReturnNode(ExpressionNode value) {
        this.value = value;
    }

    public ExpressionNode getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
