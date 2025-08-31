package AST;

import java.util.List;

public class InterpolationExpression implements AstNode {
    public String baseIdentifier;
    public List<String> propertyChain;

    public InterpolationExpression(String baseIdentifier, List<String> propertyChain) {
        this.baseIdentifier = baseIdentifier;
        this.propertyChain = propertyChain;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitIdentifierExpression(new IdentifierExpression(baseIdentifier, propertyChain));
    }

    @Override
    public String toString() {
        if (propertyChain.isEmpty()) return baseIdentifier;
        return baseIdentifier + "." + String.join(".", propertyChain);
    }

    public String generate() {
        return "{{ " + toString() + " }}";
    }


    public String generateJs() {
        if (baseIdentifier == null || baseIdentifier.isEmpty()) {
            return "// invalid interpolation expression";
        }
        if (propertyChain == null || propertyChain.isEmpty()) {
            return baseIdentifier;
        }
        StringBuilder sb = new StringBuilder(baseIdentifier);
        for (String prop : propertyChain) {
            sb.append(".").append(prop);
        }
        return sb.toString();
    }

    public String generateCss() {
        return ".interpolation-expression { color: purple; font-style: italic; }";
    }
}
