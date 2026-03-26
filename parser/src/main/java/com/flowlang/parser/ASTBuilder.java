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
    public Node visitPrintStmt(com.flowlang.parser.FlowLangParser.PrintStmtContext ctx){
        String text = stripQuotes(ctx.STRING().getText());
        return new PrintNode(text);
    }


    @Override
    public Node visitReturnStmt(com.flowlang.parser.FlowLangParser.ReturnStmtContext ctx){
        String text = stripQuotes(ctx.STRING().getText());
        return new ReturnNode(text);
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

    private String stripQuotes(String str) {
        return str.substring(1, str.length() - 1);
    }
}
