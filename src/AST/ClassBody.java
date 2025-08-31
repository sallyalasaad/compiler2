package AST;

import java.util.List;

public class ClassBody implements AstNode {
    public final List<AstNode> members;

    public ClassBody(List<AstNode> members) {
        this.members = members;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitClassBody(this);
    }

    @Override
    public String toString() {
        return "ClassBody{" +
                "members=" + members +
                '}';
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='class-body'>{<br>");
        for (AstNode member : members) {
            sb.append("&nbsp;&nbsp;").append(member.generate()).append("<br>");
        }
        sb.append("}</div>");
        return sb.toString();
    }

    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (AstNode member : members) {
            sb.append("  ").append(member.generateJs()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }

    public String generateCss() {
        return ".class-body {\n" +
                "    background-color: #fafafa;\n" +
                "    border-left: 3px solid #ccc;\n" +
                "    padding: 8px;\n" +
                "    margin: 6px 0;\n" +
                "    font-family: monospace;\n" +
                "}";
    }

}
