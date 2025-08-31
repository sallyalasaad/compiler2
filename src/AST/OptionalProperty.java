package AST;

public class OptionalProperty implements AstNode {
    public final String name;
    public final String type;

    public OptionalProperty(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitOptionalProperty(this);
    }

    @Override
    public String toString() {
        return "OptionalProperty{name='" + name + "', type='" + type + "'}";
    }

    public String generate() {
        return "<div class='optional-prop'>" +
                name + "?: <i>" + type + "</i>" +
                "</div>";
    }


    public String generateJs() {
        if (name == null || name.isEmpty()) {
            return "// invalid optional property";
        }

        return name + ": undefined";
    }

    public String generateCss() {
        if (name == null || name.isEmpty()) {
            return "/* invalid optional property */";
        }

        return "/* " + name + "?: " + type + " */";
    }

}