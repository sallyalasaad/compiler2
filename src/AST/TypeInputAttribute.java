package AST;

public class TypeInputAttribute implements Attribute {
    public String value;

    public TypeInputAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTypeInputAttribute(this);
    }

    @Override
    public String toString() {
        return "type=\"" + value + "\"";
    }
    public String generate() {
        return " type=\"" + value + "\"";
    }

    @Override
    public String generateJs() {

        return "input.setAttribute(\"type\", \"" + value + "\");";
    }


    @Override
    public String generateCss() {

        return "input[type=\"" + value + "\"] {\n  /* styles here */\n}";
    }

}
