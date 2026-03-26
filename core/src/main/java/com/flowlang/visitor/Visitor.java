package com.flowlang.visitor;

import com.flowlang.ast.EventNode;
import com.flowlang.ast.PrintNode;
import com.flowlang.ast.ReturnNode;
import com.flowlang.ast.RouteNode;

public interface Visitor {
    void visit(RouteNode node);
    void visit(PrintNode node);
    void visit(ReturnNode node);
    void visit(EventNode node);
}
