package AST;

import java.util.List;
import java.util.stream.Collectors;

public class DivElement implements Element, Generatable{
    public List<Attribute> attributes;
    public List<Element> children;

    public DivElement(List<Attribute> attributes, List<Element> children) {
        this.attributes = attributes;
        this.children = children;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitDivElement(this);
    }

    @Override
    public String toString() {
        StringBuilder attrsStr = new StringBuilder();
        for (Attribute attr : attributes) {
            attrsStr.append(" ").append(attr.toString());
        }
        return "<div" + attrsStr + ">" + children + "</div>";
    }

    public String generate() {
        String attrs = attributes.stream()
                .map(Attribute::toString)
                .collect(Collectors.joining(" "));
        String body = children.stream()
                .map(el -> (el instanceof Generatable) ? ((Generatable) el).generate() : el.toString())
                .collect(Collectors.joining());
        return "<div " + attrs + ">" + body + "</div>";
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const div = document.createElement(\"div\");\n");


        for (Attribute attr : attributes) {
            if (attr instanceof Generatable) {
                sb.append("  ").append(((Generatable) attr).generateJs()).append("\n");
            }
        }


        for (Element child : children) {
            if (child instanceof Generatable) {
                sb.append("  div.appendChild(").append(((Generatable) child).generateJs()).append(");\n");
            }
        }

        sb.append("  return div;\n");
        sb.append("})()");
        return sb.toString();
    }
    @Override
    public String generateCss() {

        String selector = "div";
        for (Attribute attr : attributes) {
            if (attr instanceof ClassAttribute) {
                selector = "." + ((ClassAttribute) attr).value;
                break;
            }
        }
        return selector + " {\n" +
                "    padding: 8px;\n" +
                "    margin: 4px;\n" +
                "    border: 1px solid #ddd;\n" +
                "}";
    }


}