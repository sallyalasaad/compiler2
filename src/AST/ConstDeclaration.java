package AST;

public class ConstDeclaration implements AstNode {
    public final String name;
    public final AstNode expression;

    public ConstDeclaration(String name, AstNode expression) {
        this.name = name;
        this.expression = expression;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitConstDeclaration(this);
    }

    @Override
    public String toString() {
        return "ConstDeclaration{name='" + name + "', expression=" + expression + "}";
    }
    public String generate() {
        return "<div class='const-declaration'>const " + name + " = " + expression.generate() + "</div>";
    }


    public String generateJs() {
        return "const " + name + " = " + expression.generateJs() + ";";
    }

    public String generateCss() {

        return "--" + name + ": " + expression.generateCss() + ";";
    }

}
