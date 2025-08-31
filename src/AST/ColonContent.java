package AST;

public class ColonContent implements PContent {

    public ColonContent() {

    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitColonContent(this);
    }

    @Override
    public String toString() {
        return ":";
    }
    public String generate() {
        return ":";
    }
    public String generateJs
            () {
        return ":";
    }


    public String generateCss() {
        return ".colon-content {\n" +
                "    font-weight: bold;\n" +
                "    color: #333;\n" +
                "}";
    }

}
