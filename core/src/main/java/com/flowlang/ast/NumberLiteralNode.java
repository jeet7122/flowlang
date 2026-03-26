package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class NumberLiteralNode extends ExpressionNode{

    private final int value;

    public NumberLiteralNode(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
