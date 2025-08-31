package AST;

import java.util.List;
import java.util.stream.Collectors;

public class TemplateProperty implements ComponentProperty {
    public List<Element> elements;

    public TemplateProperty(List<Element> elements) {
        this.elements = elements;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTemplateProperty(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Template:\n");
        for (Element el : elements) {
            sb.append("  ").append(el.toString()).append("\n");
        }
        return sb.toString();
    }

    public String generate() {

        return elements.stream()
                .map(Element::generate)
                .collect(Collectors.joining("\n"));
    }

    public String generateJs() {
        if (elements == null || elements.isEmpty()) {
            return "// empty template";
        }


        return "(() => {\n" +
                "  const fragment = document.createDocumentFragment();\n" +
                elements.stream()
                        .map(el -> {
                            if (el instanceof Generatable) {
                                return "  fragment.appendChild(" + ((Generatable) el).generateJs() + ");";
                            } else {
                                return "  // non-generatable element skipped";
                            }
                        })
                        .collect(Collectors.joining("\n")) +
                "\n  return fragment;\n" +
                "})()";
    }

    public String generateCss() {

        return "/* template has no CSS output */";
    }
}
