package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

import java.util.List;

public class RouteNode extends Node{

    private final String method;
    private final String path;
    private final List<Node> body;
    public RouteNode(String method, String path, List<Node> body){
        this.body = body;
        this.method = method;
        this.path = path;
    }

    public String getMethod() {
        return method;
    }

    public String getPath() {
        return path;
    }

    public List<Node> getBody() {
        return body;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
