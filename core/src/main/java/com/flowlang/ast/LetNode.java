package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class LetNode extends Node{

    private final String variable;
    private final ExpressionNode value;

    public LetNode(String variable, ExpressionNode value) {
        this.variable = variable;
        this.value = value;
    }

    public String getVariable() {
        return variable;
    }

    public ExpressionNode getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
