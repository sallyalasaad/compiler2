package AST;

public class SelectorProperty implements ComponentProperty {
    public String value;

    public SelectorProperty(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitSelectorProperty(this);
    }

    @Override
    public String toString() {
        return "Selector: " + value;
    }

    public String generate() {

        return "<div id=\"" + value + "\"></div>";
    }
    public String generateJs() {
        return "selector: \"" + value + "\"";
    }


    public String generateCss() {

        return value;
    }

}
