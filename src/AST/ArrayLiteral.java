package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ArrayLiteral implements AstNode {
    public final List<AstNode> elements;

    public ArrayLiteral(List<AstNode> elements) {
        this.elements = elements;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitArrayLiteral(this);
    }

    @Override
    public String toString() {
        return "[" + elements.toString() + "]";
    }
    public String generate() {
        if (elements == null || elements.isEmpty()) {
            return "<span class='array-empty'>[]</span>";
        }
        String generatedElements = elements.stream()
                .map(e -> e.generate())
                .collect(Collectors.joining(", "));
        return "<div class='array-literal'>[" + generatedElements + "]</div>";
    }
    @Override
    public String generateJs() {
        if (elements == null || elements.isEmpty()) {
            return "[]";
        }
        String generatedElements = elements.stream()
                .map(e -> e.generateJs())
                .collect(Collectors.joining(", "));
        return "[" + generatedElements + "]";
    }

    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(".array-literal {\n    border: 1px solid #ccc;\n    padding: 4px;\n}\n");
        sb.append(".array-empty {\n    color: gray;\n    font-style: italic;\n}");
        return sb.toString();
    }
}
