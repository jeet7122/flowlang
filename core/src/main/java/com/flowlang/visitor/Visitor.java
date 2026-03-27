package com.flowlang.visitor;

import com.flowlang.ast.*;

public interface Visitor {
    void visit(RouteNode node);
    void visit(PrintNode node);
    void visit(ReturnNode node);
    void visit(EventNode node);
    void visit(ProgramNode node);
    void visit(StringLiteralNode node);
    void visit(IdentifierNode node);
    void visit(LetNode node);
    void visit(BinaryExpressionNode node);
    void visit(NumberLiteralNode node);
    void visit(AssignmentNode node);
}
