package AST;

public class DollarContent implements PContent {

    public DollarContent() {

    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitDollarContent(this);
    }

    @Override
    public String toString() {
        return "$";
    }

    public String generate() {
        return "$";
    }


    public String generateJs() {

        return "\"$\"";
    }

    @Override
    public String generateCss() {
        return ".dollar-content {\n" +
                "    font-weight: bold;\n" +
                "    color: gold;\n" +
                "}";
    }

}
