package AST;

public class SpreadObjectElement implements AstNode {
    public final String identifier;

    public SpreadObjectElement(String identifier) {
        this.identifier = identifier;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitSpreadObjectElement(this);
    }

    @Override
    public String toString() {
        return "SpreadObjectElement{identifier='" + identifier + "'}";
    }
    public String generate() {
        return "<span class='spread'>..." + identifier + "</span>";
    }

    public String generateJs() {
        return "..." + identifier;
    }

    public String generateCss() {

        return "/* ..." + identifier + " */";
    }

}
