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
        try{
            for(Node stmt : node.getBody()) stmt.accept(this);
        }catch (ReturnValue rv) {
            System.out.println("Response: " + rv.getValue());
        }
    }

    @Override
    public void visit(PrintNode node) {
        Object value = evaluate(node.getMessage());
        System.out.println(value);
    }

    @Override
    public void visit(ReturnNode node) {
        Object value = evaluate(node.getValue());
        throw new ReturnValue(value);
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

    @Override
    public void visit(StringLiteralNode node) {

    }

    @Override
    public void visit(IdentifierNode node) {

    }

    @Override
    public void visit(LetNode node) {
        if (context.has(node.getVariable())){
            throw new RuntimeException("Variable already exists: " + node.getVariable());
        }
        Object value = evaluate(node.getValue());
        context.set(node.getVariable(), value);
    }

    @Override
    public void visit(BinaryExpressionNode node) {

    }

    @Override
    public void visit(NumberLiteralNode node) {

    }

    @Override
    public void visit(AssignmentNode node) {
        if (!context.has(node.getVariable())){
            throw new RuntimeException("Variable not defined: " + node.getVariable());
        }
        Object value = evaluate(node.getValue());
        context.set(node.getVariable(), value);
    }

    private Object evaluate(ExpressionNode node){
        if (node instanceof StringLiteralNode s) return s.getValue();
        if (node instanceof NumberLiteralNode n) return n.getValue();
        if (node instanceof IdentifierNode id) {
            if (!context.has(id.getName())){
                throw new RuntimeException("Undefined Variable" + id.getName());
            }
            return context.get(id.getName());
        }
        if (node instanceof BinaryExpressionNode bin){
            Object left = evaluate(bin.getLeft());
            Object right = evaluate(bin.getRight());

            if (left instanceof String || right instanceof String){
                return String.valueOf(left) + String.valueOf(right);
            }
            if (left instanceof Integer l && right instanceof Integer r){
                return l + r;
            }
            throw new RuntimeException("Invalid operands for +");
        }
        throw new RuntimeException("Unknown expression type: " + node);
    }
}
