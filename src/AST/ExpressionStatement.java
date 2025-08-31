package AST;

public class ExpressionStatement implements AstNode {
    public final AstNode expression;

    public ExpressionStatement(AstNode expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitExpressionStatement(this);
    }

    @Override
    public String toString() {
        return "ExpressionStatement{expression=" + expression + "}";
    }
    @Override
    public String generate() {
        if (expression == null) {
            return "<span class='expression-empty'></span>";
        }
        return "<div class='expression-statement'>" + expression.generate() + "</div>";
    }

    public String generateJs() {
        if (expression == null) {
            return ";";
        }
        return expression.generateJs() + ";";
    }

    public String generateCss() {
        return "/* expression-statement */";
    }

}
