package AST;

public class ClassAttribute implements Attribute ,Generatable{
    public String value;

    public ClassAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitClassAttribute(this);
    }

    @Override
    public String toString() {
        return "class=\"" + value + "\"";
    }
    public String generate() {
        return " class=\"" + value + "\"";
    }

    public String generateJs() {

        return  ".setAttribute(\"class\", \"" + value + "\");";

    }

    public String generateCss() {
        return "." + value + " {\n    /* TODO: add styles */\n}";
    }
}
