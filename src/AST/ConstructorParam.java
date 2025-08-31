package AST;

public class ConstructorParam implements AstNode {
    public final String name;
    public final String type;

    public ConstructorParam(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitConstructorParam(this);
    }

    @Override
    public String toString() {
        return "ConstructorParam{name='" + name + "', type='" + type + "'}";
    }
    public String generate() {
        return "<span class='param'>" + name + "</span>";
    }



    public String generateJs() {

        return name;
    }


    public String getName() {
        return name;
    }

    @Override
    public String generateCss() {
        return ".param {\n" +
                "    margin-right: 4px;\n" +
                "    color: darkred;\n" +
                "}";
    }


}
