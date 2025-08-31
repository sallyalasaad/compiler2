package AST;

public class ConditionalInterpolationExpression implements AstNode {
    public String identifier;
    public String trueValue;
    public String falseValue;

    public ConditionalInterpolationExpression(String identifier, String trueValue, String falseValue) {
        this.identifier = identifier;
        this.trueValue = trueValue;
        this.falseValue = falseValue;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitConditionalInterpolationExpression(this);
    }

    @Override
    public String toString() {
        return identifier + " ? '" + trueValue + "' : '" + falseValue + "'";
    }

    public String generate() {
        return identifier + " ? '" + trueValue + "' : '" + falseValue + "'";
    }


    public String generateJs() {

        return identifier + " ? \"" + trueValue + "\" : \"" + falseValue + "\"";
    }


    public String generateCss() {
        return ".conditional-interpolation {\n" +
                "    font-style: italic;\n" +
                "    color: darkgreen;\n" +
                "}";
    }

}
