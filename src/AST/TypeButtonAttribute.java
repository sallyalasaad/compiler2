package AST;

public class TypeButtonAttribute implements ButtonAttribute {
    public String value;

    public TypeButtonAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTypeButtonAttribute(this);
    }

    @Override
    public String toString() {
        return "type=\"" + value + "\"";
    }

    public String generate() {
        return "type=\"" + value + "\"";
    }


    @Override
    public String generateJs() {

        return "button.setAttribute(\"type\", \"" + value + "\");";
    }

    @Override
    public char[] getName() {
        return new char[0];
    }

    @Override
    public char[] getValue() {
        return new char[0];
    }


    @Override
    public String generateCss() {

        return "button[type=\"" + value + "\"] {\n  /* styles here */\n}";
    }

}
