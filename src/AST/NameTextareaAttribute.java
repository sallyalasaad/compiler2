package AST;

public class NameTextareaAttribute implements Attribute {
    public String value;

    public NameTextareaAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNameTextareaAttribute(this);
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
        return "textarea[name=\"" + value + "\"] { border: 1px solid #ccc; padding: 5px; border-radius: 3px; }";
    }
}
