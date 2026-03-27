package com.flowlang.parser;

import com.flowlang.ast.*;

import java.util.List;
import java.util.stream.Collectors;

public class ASTBuilder extends com.flowlang.parser.FlowLangBaseVisitor<Node> {

    @Override
    public Node visitProgram(com.flowlang.parser.FlowLangParser.ProgramContext ctx){
        List<Node> statements = ctx.statement()
                .stream()
                .map(this::visit)
                .collect(Collectors.toList());

        return new ProgramNode(statements);
    }


    @Override
    public Node visitStringExpr(com.flowlang.parser.FlowLangParser.StringExprContext ctx){
        return new StringLiteralNode(stripQuotes(ctx.STRING().getText()));
    }

    @Override
    public Node visitNumberExpr(com.flowlang.parser.FlowLangParser.NumberExprContext ctx){
        return new NumberLiteralNode(Integer.parseInt(ctx.NUMBER().getText()));
    }

    @Override
    public Node visitIdentifierExpr(com.flowlang.parser.FlowLangParser.IdentifierExprContext ctx){
        return new IdentifierNode(ctx.IDENTIFIER().getText());
    }

    @Override
    public Node visitAdditionExpr(com.flowlang.parser.FlowLangParser.AdditionExprContext ctx){
        ExpressionNode left = (ExpressionNode) visit(ctx.expression(0));
        ExpressionNode right = (ExpressionNode) visit(ctx.expression(1));

        return new BinaryExpressionNode(left, "+", right);
    }

    @Override
    public Node visitPrintStmt(com.flowlang.parser.FlowLangParser.PrintStmtContext ctx){
        ExpressionNode expNode = (ExpressionNode) visit(ctx.expression());
        return new PrintNode(expNode);
    }


    @Override
    public Node visitReturnStmt(com.flowlang.parser.FlowLangParser.ReturnStmtContext ctx){
        ExpressionNode expNode = (ExpressionNode) visit(ctx.expression());
        return new ReturnNode(expNode);
    }

    public Node visitLetStmt(com.flowlang.parser.FlowLangParser.LetStmtContext ctx){
        String variable = ctx.IDENTIFIER().getText();
        ExpressionNode value = (ExpressionNode) visit(ctx.expression());
        return new LetNode(variable, value);
    }


    @Override
    public Node visitRouteStmt(com.flowlang.parser.FlowLangParser.RouteStmtContext ctx){
        String method = ctx.METHOD().getText();
        String path = ctx.PATH().getText();

        List<Node> body = ctx.block().statement()
                .stream()
                .map(this::visit)
                .collect(Collectors.toList());

        return new RouteNode(method, path, body);
    }

    @Override
    public Node visitEventStmt(com.flowlang.parser.FlowLangParser.EventStmtContext ctx){
        String eventName = ctx.IDENTIFIER().getText();

        List<Node> body = ctx.block().statement()
                .stream()
                .map(this::visit)
                .collect(Collectors.toList());

        return new EventNode(eventName, body);
    }


    @Override
    public Node visitAssignmentStmt(com.flowlang.parser.FlowLangParser.AssignmentStmtContext ctx){
        String var = ctx.IDENTIFIER().getText();
        ExpressionNode value  = (ExpressionNode) visit(ctx.expression());

        return new AssignmentNode(var,value);
    }


    private String stripQuotes(String str) {
        if (str.length() < 2) return str;
        return str.substring(1, str.length() - 1);
    }
}
