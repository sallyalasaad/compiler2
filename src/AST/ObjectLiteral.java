package AST;

import java.util.List;

public class ObjectLiteral implements AstNode {
    public final List<AstNode> elements;
    public final List<ObjectPair> pairs;

    public ObjectLiteral(List<AstNode> elements,List<ObjectPair> pairs) {
        this.elements = elements;
        this.pairs = pairs;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitObjectLiteral(this);
    }

    @Override
    public String toString() {
        return "ObjectLiteral{elements=" + elements + "}";
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='object-literal'>{<br>");
        for (ObjectPair p : pairs) {
            sb.append("&nbsp;&nbsp;").append(p.generate()).append("<br>");
        }
        sb.append("}</div>");
        return sb.toString();
    }


    public String generateJs() {
        if (pairs == null || pairs.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < pairs.size(); i++) {
            ObjectPair p = pairs.get(i);
            sb.append(p.generateJs());
            if (i < pairs.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

    public String generateCss() {
        if (pairs == null || pairs.isEmpty()) {
            return "{}";

        }
        StringBuilder sb = new StringBuilder("{\n");
        for (ObjectPair p : pairs) {
            sb.append("  ").append(p.generateCss()).append(";\n");
        }
        sb.append("}");
        return sb.toString();
    }

}
