package AST;

import java.util.List;

public class IdentifierExpression implements Expression {
    public String name;
    public List<String> propertyChain;

    public IdentifierExpression(String name, List<String> propertyChain) {
        this.name = name;
        this.propertyChain = propertyChain;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitIdentifierExpression(this);
    }

    @Override
    public String toString() {
        if (propertyChain.isEmpty()) return name;
        return name + "." + String.join(".", propertyChain);
    }
    public String generate() {
        if (propertyChain == null || propertyChain.isEmpty()) return "<span class='identifier'>" + name + "</span>";
        return "<span class='identifier'>" + name + "." + String.join(".", propertyChain) + "</span>";
    }


    public String generateJs() {
        if (propertyChain == null || propertyChain.isEmpty()) {
            return name;
        }
        return name + "." + String.join(".", propertyChain);
    }

    public String generateCss() {
        return ".identifier { color: blue; font-style: italic; }";
    }
}
