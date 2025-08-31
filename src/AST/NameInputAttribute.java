package AST;

public class NameInputAttribute implements Attribute {
    public String value;

    public NameInputAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNameInputAttribute(this);
    }

    @Override
    public String toString() {
        return "name=\"" + value + "\"";
    }
    public String generate() {
        return " name=\"" + value + "\"";
    }


    public String generateJs() {
        if (value == null || value.isEmpty()) {
            return "// invalid name attribute";
        }
        return "element.name = '" + value + "';";
    }
    public String generateCss() {
        return "input[name=\"" + value + "\"] { border: 1px solid #ccc; padding: 5px; border-radius: 3px; }";
    }
}
