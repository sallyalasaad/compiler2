package AST;

import java.util.List;
import java.util.stream.Collectors;


public class ConstructorDeclaration implements AstNode {
    public final List<ConstructorParam> params;

    public ConstructorDeclaration(List<ConstructorParam> params) {
        this.params = params;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitConstructorDeclaration(this);
    }

    @Override
    public String toString() {
        return "ConstructorDeclaration{params=" + params + "}";
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='constructor'>\n");
        for (ConstructorParam p : params) {
            sb.append(p.generate()).append(" ");
        }
        sb.append("</div>");
        return sb.toString();
    }

    public String generateJs() {

        String paramList = params.stream()
                .map(ConstructorParam::getName)
                .collect(Collectors.joining(", "));

        StringBuilder sb = new StringBuilder();
        sb.append("constructor(").append(paramList).append(") {\n");


        for (ConstructorParam p : params) {
            sb.append("  this.").append( p.getName()).append(" = ").append( p.getName()).append(";\n");
        }

        sb.append("}");
        return sb.toString();
    }
    @Override
    public String generateCss() {
        return ".constructor {\n" +
                "    border: 1px dashed #999;\n" +
                "    padding: 6px;\n" +
                "    margin: 4px 0;\n" +
                "}";
    }



}
