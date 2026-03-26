package com.flowlang.interpreter;

import java.util.HashMap;
import java.util.Map;

public class ExecutionContext {
    private final Map<String, Object> variables = new HashMap<>();

    public void set(String k, Object v){
        variables.put(k,v);
    }
    public Object get(String k){
        return variables.get(k);
    }
    public boolean has(String k){
        return variables.containsKey(k);
    }
}
