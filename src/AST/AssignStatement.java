package AST;

public class AssignStatement implements AstNode {
    public final String name;
    public final AstNode expression;

    public AssignStatement(String name, AstNode expression) {
        this.name = name;
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitAssignStatement(this);
    }

    @Override
    public String toString() {
        return "AssignStatement{name='" + name + "', expression=" + expression + "}";
    }

    public String generate() {
        return "<div class='assign'>" + name + " = " + expression.generate() + "</div>";
    }

    // ✅ لتوليد JavaScript
    public String generateJs() {
        return name + " = " + expression.generateJs() + ";";
    }
    public String generateCss() {
        return ".assign {\n    color: darkgreen;\n    font-style: italic;\n}";
    }
}
