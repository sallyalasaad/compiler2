package AST;

import java.util.List;

public class ExportedClass implements AstNode {
    public final String name;
    public final String implementedInterface;
    public final List<AstNode> body;

    public ExportedClass(String name, String implementedInterface, List<AstNode> body) {
        this.name = name;
        this.implementedInterface = implementedInterface;
        this.body = body;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitExportedClass(this);
    }

    @Override
    public String toString() {
        return "ExportedClass{name='" + name + "', implements='" +
                (implementedInterface != null ? implementedInterface : "none") +
                "', body=" + body + "}";
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='exported-class'>")
                .append("<b>export class ").append(name).append("</b>");
        if (implementedInterface != null) {
            sb.append(" implements ").append(implementedInterface);
        }
        sb.append(" {<br>");
        for (AstNode node : body) {
            sb.append("&nbsp;&nbsp;").append(node.generate()).append("<br>");
        }
        sb.append("}</div>");
        return sb.toString();
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("export class ").append(name).append(" ");


        sb.append("{\n");

        for (AstNode node : body) {
            sb.append("  ").append(node.generateJs()).append("\n");
        }

        sb.append("}\n");
        return sb.toString();
    }

    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(".").append(name.toLowerCase()).append(" {\n");
        for (AstNode node : body) {
            sb.append("  ").append(node.generateCss()).append("\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

}
