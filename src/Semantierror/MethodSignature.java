package Semantierror;


import AST.MethodParam;

import java.util.List;

public class MethodSignature {
    private final String name;
    private final List<MethodParam> params;

    public MethodSignature(String name, List<MethodParam> params) {
        this.name = name;
        this.params = params;
    }

    public String getName() {
        return name;
    }

    public List<MethodParam> getParams() {
        return params;
    }
}
