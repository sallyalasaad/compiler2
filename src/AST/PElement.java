package AST;

import java.util.List;
import java.util.stream.Collectors;

public class PElement implements Element ,Generatable{
    public List<PContent> contents;

    public PElement(List<PContent> contents) {
        this.contents = contents;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitPElement(this);
    }

    @Override
    public String toString() {
        return "<p>" + contents + "</p>";
    }

    public String generate() {
        String inner = contents.stream()
                .map(PContent::toString)
                .collect(Collectors.joining());
        return "<p>" + inner + "</p>";
    }

    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("var p = document.createElement('p');\n");
        if (contents != null && !contents.isEmpty()) {
            for (PContent content : contents) {
                sb.append("p.innerHTML += ").append(content.generateJs()).append(";\n");
            }
        }
        sb.append("document.body.appendChild(p);");
        return sb.toString();
    }
    public String generateCss() {

        return "p { margin: 8px 0; font-size: 14px; }\n";
    }

}
