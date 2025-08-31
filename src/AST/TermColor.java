package AST;

public class TermColor implements Term {
    public final String color;

    public TermColor(String color) {
        this.color = color;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTermColor(this);
    }

    @Override
    public String toString() {
        return color;
    }

    public String generate() {
        return "<span class='term-color' style='color:" + color + "'>" + color + "</span>";
    }


    public String generateJs() {

        String escaped = color.replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }

    public String generateCss() {
        return color;
    }
}


