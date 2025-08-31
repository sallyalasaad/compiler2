
package AST;

public class KeyValueObjectElement implements AstNode {
    public final String key;
    public final AstNode value;

    public KeyValueObjectElement(String key, AstNode value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitKeyValueObjectElement(this);
    }

    @Override
    public String toString() {
        return key + ": " + value.toString();
    }
    @Override
    public String generate() {
        return "<span class='key-value'>" + key + ": " + (value != null ? value.generate() : "<span class='null'>null</span>") + "</span>";
    }


    public String generateJs() {
        if (key == null || key.isEmpty()) {
            return "// invalid key-value object element";
        }
        String valueJs = (value != null) ? value.generateJs() : "null";
        return key + ": " + valueJs;
    }

    public String generateCss() {
        String valueCss = (value != null) ? value.generateCss() : "/* null */";
        return key + ": " + valueCss + ";";
    }



}