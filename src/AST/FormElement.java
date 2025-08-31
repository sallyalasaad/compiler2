package AST;

import java.util.List;
import java.util.stream.Collectors;

public class FormElement implements Element {
    public List<Element> children;
    public List<FromAttribute> attributes;

    public FormElement(List<Element> children, List<FromAttribute> attributes) {
        this.children = children;
        this.attributes = attributes;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitFormElement(this);
    }

    @Override
    public String toString() {
        return "<form " + attributes + ">" + children + "</form>";
    }

    public String generate() {
        String attrs = attributes.stream()
                .map(FromAttribute::toString)
                .collect(Collectors.joining(" "));
        String body = children.stream()
                .map(el -> (el instanceof Generatable) ? ((Generatable) el).generate() : el.toString())
                .collect(Collectors.joining());
        return "<form " + attrs + ">" + body + "</form>";
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const form = document.createElement(\"form\");\n");


        for (FromAttribute attr : attributes) {
            if (attr instanceof Generatable) {
                sb.append("  ").append(((Generatable) attr).generateJs()).append("\n");
            }
        }


        for (Element child : children) {
            if (child instanceof Generatable) {
                sb.append("  form.appendChild(").append(((Generatable) child).generateJs()).append(");\n");
            }
        }

        sb.append("  return form;\n");
        sb.append("})()");
        return sb.toString();
    }



    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append("form {\n");


        for (FromAttribute attr : attributes) {
            if (attr instanceof Generatable) {
                sb.append("  ").append(((Generatable) attr).generateCss()).append("\n");
            }
        }

        sb.append("}\n");


        for (Element child : children) {
            if (child instanceof Generatable) {
                sb.append(((Generatable) child).generateCss()).append("\n");
            }
        }

        return sb.toString();
    }

}