package AST;

public class PropertyAssign implements AstNode {
    public final String name;
    public final AstNode expression;

    public PropertyAssign(String name, AstNode expression) {
        this.name = name;
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitPropertyAssign(this);
    }

    @Override
    public String toString() {
        return "PropertyAssign{name='" + name + "', expression=" + expression + "}";
    }
    public String generate() {
        String expr = (expression != null) ? expression.generate() : "";
        return "<div class='property-assign'>" +
                name + " = " + expr +
                "</div>";
    }
    public String generateJs() {
        String exprJs = (expression != null) ? expression.generateJs() : "null";
        return name + " = " + exprJs + ";";
    }
    public String generateCss() {
        String exprCss = (expression != null) ? expression.generateCss() : "";
        return name + ": " + exprCss + ";";
    }


}