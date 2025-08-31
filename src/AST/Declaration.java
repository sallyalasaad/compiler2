package AST;

import java.util.List;
import java.util.stream.Collectors;


public class Declaration implements AstNode {
    public final String property;
    public final List<Term> value;

    public Declaration(String property, List<Term> value) {
        this.property = property;
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitDeclaration(this);
    }

    @Override
    public String toString() {
        return "Declaration{property='" + property + "', value=" + value + "}";
    }

    public String generate() {
        String vals = value.stream().map(Term::generate).collect(Collectors.joining(" "));
        return "<div class='declaration'><span class='property'>" + property + "</span>: " + vals + ";</div>";
    }


    public String generateJs() {
        String vals = value.stream().map(Term::generateJs).collect(Collectors.joining(" "));
        return  ".style." + property + " = \"" + vals + "\";";
    }
    @Override
    public String generateCss() {
        return ".declaration {\n" +
                "    color: darkblue;\n" +
                "    font-family: monospace;\n" +
                "}\n" +
                ".property {\n" +
                "    font-weight: bold;\n" +
                "}";
    }

}
