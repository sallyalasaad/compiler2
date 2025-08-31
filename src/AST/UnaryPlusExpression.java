package AST;

import java.util.List;

public class UnaryPlusExpression implements AstNode {
    public final AstNode expression;

    public UnaryPlusExpression(AstNode expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitUnaryPlusExpression(this);
    }

    @Override
    public String toString() {
        return "+" + expression.toString();
    }
    public String generate() {
        return "<span class='unary'>+" + (expression != null ? expression.generate() : "<span class='null'>null</span>") + "</span>";
    }

    @Override
    public String generateJs() {
        if (expression == null) return "+null";
        if (expression instanceof GeneratableJs) {
            return "+" + ((GeneratableJs) expression).generateJs();
        }
        return "+" + expression.toString();
    }

    @Override
    public String generateCss() {
        if (expression == null) return "/* +null */";
        if (expression instanceof Generatable) {
            return "/* +" + ((Generatable) expression).generateCss() + " */";
        }
        return "/* +" + expression.toString() + " */";
    }

}