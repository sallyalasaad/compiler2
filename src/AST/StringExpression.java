package AST;

public class StringExpression implements AstNode {
    public final String value;

    public StringExpression(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitStringExpression(this);
    }

    @Override
    public String toString() {
        return '"' + value + '"';
    }
    public String generate() {
        return "<span class='string'>\"" + value + "\"</span>";
    }

    public String generateJs() {

        String escaped = value.replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }

    public String generateCss() {

        return "\"" + value.replace("\"", "\\\"") + "\"";
    }

}
