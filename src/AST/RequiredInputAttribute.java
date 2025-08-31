package AST;

public class RequiredInputAttribute implements Attribute {

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitRequiredInputAttribute(this);
    }

    @Override
    public String toString() {
        return "required";
    }
    public String generate() {
        return " required";
    }
    public String generateJs() {
        return "required: true";
    }

    public String generateCss() {

        return "/* required */";
    }

}
