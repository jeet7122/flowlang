package com.flowlang.interpreter;

public class ReturnValue extends RuntimeException{
    private final Object value;

    public ReturnValue(Object value){
        this.value = value;
    }
    public Object getValue() {
        return value;
    }
}
