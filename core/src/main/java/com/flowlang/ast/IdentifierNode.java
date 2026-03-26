package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class IdentifierNode extends ExpressionNode{

    private final String name;

    public IdentifierNode(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
