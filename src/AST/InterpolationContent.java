package AST;

public class InterpolationContent implements H2Content {
    public InterpolationExpression expression;

    public InterpolationContent(InterpolationExpression expression) {
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitInterpolationContent(this);
    }

    @Override
    public String toString() {
        return "{{ " + expression.toString() + " }}";
    }

    public String generate() {
        return "{{ " + expression.generate() + " }}";
    }


    public String generateJs() {
        if (expression == null) {
            return "// invalid interpolation content";
        }
        return expression.generateJs();
    }

    public String generateCss() {
        return ".interpolation-content { color: purple; font-weight: bold; }";
    }
}
