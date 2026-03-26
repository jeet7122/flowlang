package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

import java.util.List;

public class ProgramNode extends Node{

    private final List<Node> statements;


    public List<Node> getStatements() {
        return statements;
    }

    public ProgramNode(List<Node> statements) {
        this.statements = statements;
    }


    @Override
    public void accept(Visitor visitor) {
        for(Node stmt: statements){
            stmt.accept(visitor);
        }
    }
}
