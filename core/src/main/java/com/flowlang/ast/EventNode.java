package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

import java.util.List;

public class EventNode extends Node{

    private final String eventName;
    private final List<Node> body;

    public EventNode(String eventName, List<Node> body) {
        this.eventName = eventName;
        this.body = body;
    }

    public String getEventName() {
        return eventName;
    }

    public List<Node> getBody() {
        return body;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
