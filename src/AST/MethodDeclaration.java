package AST;

import java.util.List;
import java.util.stream.Collectors;

public class MethodDeclaration implements AstNode {
    public final String name;
    public final List<MethodParam> parameters;
    public final AstNode body;

    public MethodDeclaration(String name, List<MethodParam> parameters, AstNode body) {
        this.name = name;
        this.parameters = parameters;
        this.body = body;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitMethodDeclaration(this);
    }

    @Override
    public String toString() {
        return "MethodDeclaration{" +
                "name='" + name + '\'' +
                ", parameters=" + parameters +
                ", body=" + body +
                '}';
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='method'>\n");
        sb.append("<div class='method-name'>").append(name).append("</div>\n");
        sb.append("<div class='parameters'>");
        for (int i = 0; i < parameters.size(); i++) {
            sb.append(parameters.get(i).name);
            if (i < parameters.size() - 1) sb.append(", ");
        }
        sb.append("</div>\n");
        sb.append("<div class='body'>").append(body.generate()).append("</div>\n");
        sb.append("</div>");
        return sb.toString();
    }


    public String generateJs() {
        if (name == null || name.isEmpty()) {
            return "// invalid method declaration";
        }
        String paramsJs = "";
        if (parameters != null && !parameters.isEmpty()) {
            paramsJs = parameters.stream()
                    .map(p -> p.name)
                    .collect(Collectors.joining(", "));
        }
        String bodyJs = (body != null) ? body.generateJs() : "";
        return "function " + name + "(" + paramsJs + ") {\n" + bodyJs + "\n}";
    }
    public String generateCss() {
        return ".key-value { color: brown; } .null { color: red; font-style: italic; }";
    }
}
