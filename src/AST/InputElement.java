package AST;

public class InputElement implements Element {
    public String type;
    public String name;

    public InputElement(String type, String name) {
        this.type = type;
        this.name = name;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitInputElement(this);
    }


    @Override
    public String toString() {
        return "InputElement: type=" + type + ", name=" + name;
    }
    public String generate() {
        StringBuilder sb = new StringBuilder("<input");
        if (type != null && !type.isEmpty()) {
            sb.append(" type=\"").append(type).append("\"");
        }
        if (name != null && !name.isEmpty()) {
            sb.append(" name=\"").append(name).append("\"");
        }
        sb.append(" />");
        return sb.toString();
    }

    public String generateJs() {
        if ((type == null || type.isEmpty()) && (name == null || name.isEmpty())) {
            return "// invalid input element";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("var input = document.createElement('input');\n");
        if (type != null && !type.isEmpty()) {
            sb.append("input.type = '").append(type).append("';\n");
        }
        if (name != null && !name.isEmpty()) {
            sb.append("input.name = '").append(name).append("';\n");
        }
        sb.append("document.body.appendChild(input);");
        return sb.toString();
    }

    public String generateCss() {
        return "input { padding: 5px; border: 1px solid #ccc; border-radius: 3px; }";
    }

}
