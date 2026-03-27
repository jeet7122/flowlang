package com.flowlang.cli;

import com.flowlang.ast.*;
import com.flowlang.visitor.Visitor;

public class TestVisitor implements Visitor {
    @Override
    public void visit(RouteNode node) {
        System.out.println("Route: " + node.getMethod() + " " + node.getPath());
        for (Node stmt: node.getBody()){
            stmt.accept(this);
        }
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
        for (Node stmt : node.getBody()){
            stmt.accept(this);
        }
    }

    @Override
    public void visit(ProgramNode node) {
        for (Node stmt: node.getStatements()){
            stmt.accept(this);
        }
    }

    @Override
    public void visit(StringLiteralNode node) {

    }

    @Override
    public void visit(IdentifierNode node) {

    }

    @Override
    public void visit(LetNode node) {

    }

    @Override
    public void visit(BinaryExpressionNode node) {

    }

    @Override
    public void visit(NumberLiteralNode node) {

    }

    @Override
    public void visit(AssignmentNode node) {

    }
}
