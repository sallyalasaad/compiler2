package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ButtonElement implements Element, Generatable {
    public List<ButtonAttribute> attributes;

    public ButtonElement(List<ButtonAttribute> attributes) {
        this.attributes = attributes;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitButtonElement(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("<button");
        for (ButtonAttribute attr : attributes) {
            sb.append(" ").append(attr.toString());
        }
        sb.append("></button>");
        return sb.toString();
    }
    public String generate() {
        String attrs = attributes.stream()
                .map(ButtonAttribute::toString)
                .collect(Collectors.joining(" "));
        return "<button " + attrs + "></button>";
    }

    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const btn = document.createElement(\"button\");\n");

        for (ButtonAttribute attr : attributes) {

            sb.append("  btn.setAttribute(\"")
                    .append(attr.getName())
                    .append("\", \"")
                    .append(attr.getValue())
                    .append("\");\n");
        }

        sb.append("  document.body.appendChild(btn);\n");
        sb.append("  return btn;\n");
        sb.append("})()");
        return sb.toString();
    }
    public String generateCss() {

        String classAttr = attributes.stream()
                .filter(a -> String.valueOf(a.getName()).equals("class"))
                .map(a -> "." + String.valueOf(a.getValue()))
                .findFirst()
                .orElse("button");

        return classAttr + " {\n    /* button styles */\n}";
    }
}
