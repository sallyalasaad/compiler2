package AST;

public class FromAttribute {
    public String name;
    public String value;

    public FromAttribute(String name, String value) {
        this.name = name;
        this.value = value;
    }

    @Override
    public String toString() {
        return name + "=\"" + value + "\"";
    }

    public String generate() {
        return name + "=\"" + value + "\"";
    }

    public String generateJs() {
        return  ".setAttribute(\"" + name + "\", \"" + value + "\");";
    }
    public String generateCss() {

        return name + ": " + value + ";";
    }



}