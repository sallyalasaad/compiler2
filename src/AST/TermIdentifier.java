package AST;

public class TermIdentifier implements Term {
    public final String name;

    public TermIdentifier(String name) {
        this.name = name;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTermIdentifier(this);
    }

    @Override
    public String toString() {
        return name;
    }

    public String generate() {
        return "<span class='term-identifier'>" + name + "</span>";
    }


    public String generateJs() {
        return name;
    }

    public String generateCss() {
        return "." + name;
    }

}