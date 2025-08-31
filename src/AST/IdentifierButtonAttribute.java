package AST;

public class IdentifierButtonAttribute implements ButtonAttribute {
    public String name;

    public IdentifierButtonAttribute(String name) {
        this.name = name;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitIdentifierButtonAttribute(this);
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

    @Override
    public char[] getName() {
        return new char[0];
    }

    @Override
    public char[] getValue() {
        return new char[0];
    }

    public String generateCss() {
        return "button[" + name + "] { /* style for button attribute */ }";
    }
}
