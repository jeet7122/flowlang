package com.flowlang.interpreter;

import com.flowlang.ast.*;
import com.flowlang.visitor.Visitor;

public class FlowInterpreter implements Visitor {

    private final ExecutionContext context;

    public FlowInterpreter(ExecutionContext context) {
        this.context = context;
    }

    public void accept(Node node){
        node.accept(this);
    }

    @Override
    public void visit(RouteNode node) {
        System.out.println("Route: " + node.getMethod() + " " + node.getPath());
        for (Node stmt : node.getBody()) stmt.accept(this);
    }

    @Override
    public void visit(PrintNode node) {
        System.out.println(node.getMessage());
    }

    @Override
    public void visit(ReturnNode node) {
        System.out.println("Return: " + node.getValue());
    }

    @Override
    public void visit(EventNode node) {
        System.out.println("Event: " + node.getEventName());
        for (Node stmt : node.getBody()) stmt.accept(this);
    }

    @Override
    public void visit(ProgramNode node) {
        for (Node stmt : node.getStatements()) stmt.accept(this);
    }
}
