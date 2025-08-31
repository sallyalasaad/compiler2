package AST;

public class IdentifierContent implements PContent {
    public String name;

    public IdentifierContent(String name) {
        this.name = name;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitIdentifierContent(this);
    }

    @Override
    public String toString() {
        return name;
    }
    public String generate() {
        return name;
    }


    public String generateJs() {

        return ".setAttribute(\"" + name + "\", \"\");";
    }

    public String generateCss() {
        return "." + name.toLowerCase() + " { /* custom style */ }";
    }
}
