package AST;

public class NumberExpression implements AstNode {
    public final String value;

    public NumberExpression(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNumberExpression(this);
    }

    @Override
    public String toString() {
        return value;
    }

    public String generate() {
        return "<span class='number'>" + value + "</span>";
    }

    public String generateJs() {
        if (value == null || value.isEmpty()) {
            return "0";
        }
        return value;
    }
    public String generateCss() {
        return ".number { color: purple; font-weight: bold; }";
    }

}