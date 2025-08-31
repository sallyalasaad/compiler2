package AST;

import java.util.List;
import java.util.stream.Collectors;

public class H2Element implements Element , Generatable{
    public List<H2Content> contents;

    public H2Element(List<H2Content> contents) {
        this.contents = contents;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitH2Element(this);
    }

    @Override
    public String toString() {
        return "H2Element:\n" +
                "  Contents: " + contents;
    }

    public String generate() {
        String inner = contents.stream()
                .map(H2Content::toString)
                .collect(Collectors.joining());
        return "<h2>" + inner + "</h2>";
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const h2 = document.createElement(\"h2\");\n");

        for (H2Content content : contents) {

            if (content instanceof Generatable) {
                sb.append("  h2.append(").append(((Generatable) content).generateJs()).append(");\n");
            } else {
                sb.append("  h2.textContent += \"").append(content.toString()).append("\";\n");
            }
        }

        sb.append("  return h2;\n");
        sb.append("})()");
        return sb.toString();
    }

    public String generateCss() {
        return "h2 { font-size: 1.5em; font-weight: bold; margin: 10px 0; }";
    }

}
