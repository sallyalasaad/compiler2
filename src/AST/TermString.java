package AST;

public class TermString implements Term {
    public final String value;

    public TermString(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTermString(this);
    }

    @Override
    public String toString() {
        return "\"" + value + "\"";
    }
    public String generate() {
        return "<span class='term-string'>\"" + value + "\"</span>";
    }


    public String generateJs() {

        String escaped = value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }
    public String generateCss() {

        return "\"" + value + "\"";
    }
}
