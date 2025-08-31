package AST;

public class PlaceholderTextareaAttribute implements Attribute {
    public String value;

    public PlaceholderTextareaAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitPlaceholderTextareaAttribute(this);
    }

    @Override
    public String toString() {
        return "placeholder=\"" + value + "\"";
    }
    public String generate() {
        return " placeholder=\"" + value + "\"";
    }


    public String generateJs() {
        if (value == null || value.isEmpty()) {
            return "// invalid placeholder attribute";
        }
        return "element.placeholder = '" + value + "';";
    }
    public String generateCss() {
        if (value == null || value.isEmpty()) {
            return "/* invalid placeholder attribute */";
        }
        return "textarea::placeholder { content: '" + value + "'; }";
    }

}
