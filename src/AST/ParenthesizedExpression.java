package AST;

public class ParenthesizedExpression implements AstNode {
    public final AstNode expression;

    public ParenthesizedExpression(AstNode expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitParenthesizedExpression(this);
    }

    @Override
    public String toString() {
        return "(" + expression.toString() + ")";
    }
    public String generate() {
        return "<span class='parenthesis'>( " + (expression != null ? expression.generate() : "<span class='null'>null</span>") + " )</span>";
    }

    public String generateJs() {
        if (expression == null) {
            return "(null)";
        }
        return "(" + expression.generateJs() + ")";
    }


    public String generateCss() {
        if (expression == null) {
            return "(null)";
        }
        return "(" + expression.generateCss() + ")";
    }

}