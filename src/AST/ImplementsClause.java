package AST;

public class ImplementsClause implements AstNode {
    public final String interfaceName;

    public ImplementsClause(String interfaceName) {
        this.interfaceName = interfaceName;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitImplementsClause(this);
    }

    @Override
    public String toString() {
        return "ImplementsClause{interface='" + interfaceName + "'}";
    }
    public String generate() {
        return "<div class='implements'>implements " + interfaceName + "</div>";
    }


    public String generateJs() {

        return "// implements " + interfaceName;
    }
    public String generateCss() {
        return ".implements { font-style: italic; color: gray; }";
    }
}
