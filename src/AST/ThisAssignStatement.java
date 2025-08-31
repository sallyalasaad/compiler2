package AST;

public class ThisAssignStatement implements AstNode {
    public final String property;
    public final AstNode expression;

    public ThisAssignStatement(String property, AstNode expression) {
        this.property = property;
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitThisAssignStatement(this);
    }

    @Override
    public String toString() {
        return "ThisAssignStatement{property='" + property + "', expression=" + expression + "}";
    }
    public String generate() {
        return "<div class='this-assign'>this." + property + " = " + expression.generate() + "</div>";
    }


    public String generateJs() {
        String exprJs = (expression != null)
                ? (expression instanceof GeneratableJs
                ? ((GeneratableJs) expression).generateJs()
                : expression.toString())
                : "undefined";

        return "this." + property + " = " + exprJs + ";";
    }

    public String generateCss() {
        String exprCss = (expression != null)
                ? (expression instanceof Generatable
                ? ((Generatable) expression).generateCss()
                : expression.toString())
                : "initial";

        return "." + property + " { value: " + exprCss + "; }";
    }

}
