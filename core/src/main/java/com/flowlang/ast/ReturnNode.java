package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public class ReturnNode extends Node{

    private final String value;

    public ReturnNode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
