package AST;

public class NullExpression implements AstNode {
    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNullExpression(this);
    }

    @Override
    public String toString() {
        return "null";
    }

    public String generate() {
        return "<span class='null'>null</span>";
    }

    public String generateJs() {
        return "null";
    }

    public String generateCss() {
        return "/* null value */";
    }
}
