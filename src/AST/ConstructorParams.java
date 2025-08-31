package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ConstructorParams implements AstNode {
    public final List<ConstructorParam> params;

    public ConstructorParams(List<ConstructorParam> params) {
        this.params = params;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitConstructorParams(this);
    }

    @Override
    public String toString() {
        return params.toString();
    }
    @Override
    public String generate() {
        if (params == null || params.isEmpty()) return "<span class='constructor-params'></span>";
        return "<span class='constructor-params'>" +
                params.stream()
                        .map(p -> p.generate())
                        .collect(Collectors.joining(", ")) +
                "</span>";
    }

    public String generateJs() {
        if (params == null || params.isEmpty()) return "";

        return params.stream()
                .map(p -> p.generateJs())
                .collect(Collectors.joining(", "));
    }

    @Override
    public String generateCss() {
        return ".constructor-params {\n" +
                "    font-style: italic;\n" +
                "    color: #555;\n" +
                "}";
    }


}
