package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ThisMethodCallStatement implements AstNode {
    public final String object;
    public final String method;
    public final List<AstNode> arguments;

    public ThisMethodCallStatement(String object, String method, List<AstNode> arguments) {
        this.object = object;
        this.method = method;
        this.arguments = arguments;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitThisMethodCallStatement(this);
    }

    @Override
    public String toString() {
        return "ThisMethodCallStatement{object='" + object + "', method='" + method + "', arguments=" + arguments + "}";
    }
    @Override
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='this-method-call'>");
        sb.append("<span class='object'>").append(object).append("</span>.");
        sb.append("<span class='method'>").append(method).append("</span>(");
        if (arguments != null && !arguments.isEmpty()) {
            sb.append(arguments.stream()
                    .map(arg -> arg.generate())
                    .collect(Collectors.joining(", ")));
        }
        sb.append(")</div>");
        return sb.toString();
    }


    @Override
    public String generateJs() {
        String argsJs = (arguments != null && !arguments.isEmpty())
                ? arguments.stream()
                .map(arg -> (arg instanceof GeneratableJs)
                        ? ((GeneratableJs) arg).generateJs()
                        : arg.toString())
                .collect(Collectors.joining(", "))
                : "";


        return "this." + object + "." + method + "(" + argsJs + ");";
    }

    public String generateCss() {
        String argsCss = (arguments != null && !arguments.isEmpty())
                ? arguments.stream()
                .map(arg -> (arg instanceof Generatable)
                        ? ((Generatable) arg).generateCss()
                        : arg.toString())
                .collect(Collectors.joining(", "))
                : "";


        return "." + object + " { " + method.toLowerCase() + ": " + argsCss + "; }";
    }

}
