package AST;

public class ObjectPair implements AstNode {
    public final String key;
    public final AstNode value;

    public ObjectPair(String key, AstNode value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitObjectPair(this);
    }

    @Override
    public String toString() {
        return "ObjectPair{key='" + key + "', value=" + value + "}";
    }
    public String generate() {
        String val = (value != null) ? value.generate() : "null";
        return "<div class='object-pair'><b>" + key + "</b>: " + val + "</div>";
    }

    public String generateJs() {
        if (key == null || key.isEmpty()) {
            return "// invalid object pair";
        }
        String valueJs = (value != null) ? value.generateJs() : "null";
        return key + ": " + valueJs;
    }

    public String generateCss() {
        if (key == null || key.isEmpty()) {
            return "/* invalid object pair */";
        }
        String valueCss = (value != null) ? value.generateCss() : "null";
        return key + ": " + valueCss;
    }

}
