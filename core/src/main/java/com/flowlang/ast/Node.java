package com.flowlang.ast;

import com.flowlang.visitor.Visitor;

public abstract class Node {
    public abstract void accept(Visitor visitor);
}
