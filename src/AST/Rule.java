package AST;

import java.util.List;
import java.util.stream.Collectors;

public class Rule implements AstNode {
    public List<String> selectors;
    public List<Declaration> declarations;

    public Rule(List<String> selectors, List<Declaration> declarations) {
        this.selectors = selectors;
        this.declarations = declarations;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitRule(this);
    }

    @Override
    public String toString() {
        return "Rule{" + "selectors=" + selectors + ", declarations=" + declarations + '}';
    }

    public String generate() {
        String sels = String.join(", ", selectors);
        String decls = declarations.stream().map(Declaration::generate).collect(Collectors.joining("\n"));
        return "<div class='rule'><span class='selectors'>" + sels + "</span> {" + decls + "}</div>";
    }

    public String generateJs() {
        String sels = selectors.stream()
                .map(s -> "\"" + s + "\"")
                .collect(Collectors.joining(", "));

        String decls = declarations.stream()
                .map(Declaration::generateJs)
                .collect(Collectors.joining(", "));

        return "{ selectors: [" + sels + "], declarations: { " + decls + " } }";
    }

    public String generateCss() {
        String sels = String.join(", ", selectors);
        StringBuilder sb = new StringBuilder();
        sb.append(sels).append(" {\n");
        for (Declaration d : declarations) {
            sb.append("  ").append(d.generateCss()).append(";\n");
        }
        sb.append("}");
        return sb.toString();
    }

}
