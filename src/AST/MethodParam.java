package AST;

public class MethodParam implements AstNode {
    public final String name;
    public final String type;

    public MethodParam(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitMethodParam(this);
    }

    @Override
    public String toString() {
        return name + ":" + type;
    }

    public String generate() {
        return "<span class='param'>" + name + "</span>";
    }

    public String generateJs() {
        if (name == null || name.isEmpty()) {
            return "// invalid method parameter";
        }
        return name;
    }
    public String generateCss() {
        return ".param { color: blue; font-weight: bold; }";
    }
}
