package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ComponentDeclaration implements AstNode  {
    public List<ComponentProperty> properties;

    public ComponentDeclaration(List<ComponentProperty> properties) {
        this.properties = properties;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitComponentDeclaration(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Component:\n");
        for (ComponentProperty prop : properties) {
            sb.append("  ").append(prop.toString()).append("\n");
        }
        return sb.toString();
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class=\"component\">\n");
        for (ComponentProperty prop : properties) {
            sb.append("  ").append(prop.generate()).append("\n");
        }
        sb.append("</div>");
        return sb.toString();
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const component = document.createElement(\"div\");\n");
        sb.append("  component.setAttribute(\"class\", \"component\");\n");

        for (ComponentProperty prop : properties) {
            sb.append("  ").append(prop.generateJs()).append("\n");
        }

        sb.append("  document.body.appendChild(component);\n");
        sb.append("  return component;\n");
        sb.append("})()");
        return sb.toString();
    }


    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(".component {\n")
                .append("    border: 2px solid #444;\n")
                .append("    border-radius: 6px;\n")
                .append("    padding: 12px;\n")
                .append("    margin: 8px 0;\n")
                .append("    background-color: #f5f5f5;\n")
                .append("}\n");

        for (ComponentProperty prop : properties) {
            sb.append(prop.generateCss()).append("\n");
        }

        return sb.toString();
    }

}
