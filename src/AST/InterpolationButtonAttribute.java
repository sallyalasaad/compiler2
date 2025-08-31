package AST;

public class InterpolationButtonAttribute implements ButtonAttribute {
    public String identifier;
    public String trueValue;

    public String falseValue;

    public InterpolationButtonAttribute(String identifier, String trueValue, String falseValue) {
        this.identifier = identifier;
        this.trueValue = trueValue;
        this.falseValue = falseValue;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitInterpolationButtonAttribute(this);
    }

    @Override
    public String toString() {
        if (trueValue != null && falseValue != null) {
            return "{{" + identifier + " ? '" + trueValue + "' : '" + falseValue + "'}}";
        }
        return "{{" + identifier + "}}";
    }

    public String generate() {
        if (trueValue != null && falseValue != null) {
            return "{{" + identifier + " ? '" + trueValue + "' : '" + falseValue + "'}}";
        }
        return "{{" + identifier + "}}";
    }

    public String generateJs() {
        if (identifier == null || identifier.isEmpty()) {
            return "// invalid interpolation attribute";
        }
        if (trueValue != null && falseValue != null) {
            return "(" + identifier + " ? '" + trueValue + "' : '" + falseValue + "')";
        }
        return identifier;
    }

    @Override
    public char[] getName() {
        return new char[0];
    }

    @Override
    public char[] getValue() {
        return new char[0];
    }

    public String generateCss() {
        return "button[data-interpolation] { color: purple; font-weight: bold; }";
    }
}
