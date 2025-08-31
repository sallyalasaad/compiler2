package AST;

public class BooleanExpression implements AstNode {
    public final boolean value;

    public BooleanExpression(boolean value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitBooleanExpression(this);
    }

    @Override
    public String toString() {
        return Boolean.toString(value);
    }
    public String generate() {
        return "<span class='boolean'>" + value + "</span>";
    }

    public String generateJs() {
        return Boolean.toString(value);
    }

    public String generateCss() {
        return ".boolean {\n    color: blue;\n    font-weight: bold;\n}";
    }
}