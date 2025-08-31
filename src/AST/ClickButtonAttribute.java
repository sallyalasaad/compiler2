package AST;

public class ClickButtonAttribute implements ButtonAttribute {
    public String value;

    public ClickButtonAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitClickButtonAttribute(this);
    }

    @Override
    public String toString() {
        return "(click)=\"" + value + "\"";
    }
    public String generate() {
        return "(click)=\"" + value + "\"";
    }


    public String generateJs() {

        return  ".addEventListener(\"click\", function() { " + value + "; });";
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
        return "button[click] {\n" +
                "    cursor: pointer;\n" +
                "    background-color: #007bff;\n" +
                "    color: white;\n" +
                "    border: none;\n" +
                "    padding: 6px 12px;\n" +
                "    border-radius: 4px;\n" +
                "}\n" +
                "button[click]:hover {\n" +
                "    background-color: #0056b3;\n" +
                "}";
    }

}
