package AST;

import java.util.List;

public class PropertyWithObject implements AstNode {
    public final String name;
    public final String type;
    public final List<ObjectPair> value;

    public PropertyWithObject(String name, String type, List<ObjectPair> value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitPropertyWithObject(this);
    }

    @Override
    public String toString() {
        return "PropertyWithObject{name='" + name + "', type='" + type + "', value=" + value + "}";
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='property-with-object'>")
                .append("<b>").append(name).append("</b>: <i>").append(type).append("</i> {<br>");
        for (ObjectPair pair : value) {
            sb.append("&nbsp;&nbsp;").append(pair.generate()).append("<br>");
        }
        sb.append("}</div>");
        return sb.toString();
    }

    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(": {");
        for (int i = 0; i < value.size(); i++) {
            sb.append(value.get(i).generateJs());
            if (i < value.size() - 1) sb.append(", ");
        }
        sb.append("}");
        return sb.toString();
    }
    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" {\n");
        for (ObjectPair pair : value) {
            sb.append("  ").append(pair.generateCss()).append(";\n");
        }
        sb.append("}\n");
        return sb.toString();
    }

}