package AST;

public class StringContent implements H2Content {
    public String text;

    public StringContent(String text) {
        this.text = text;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitStringContent(this);
    }

    @Override
    public String toString() {
        return text;
    }

    public String generate() {
        return text;
    }


    public String generateJs() {

        return "\"" + text.replace("\"", "\\\"") + "\"";
    }

    public String generateCss() {
        return "\"" + text.replace("\"", "\\\"") + "\"";
    }

}
