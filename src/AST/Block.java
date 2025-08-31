package AST;

import java.util.List;

public class Block implements AstNode {
    public final List<AstNode> statements;

    public Block(List<AstNode> statements) {
        this.statements = statements;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitBlock(this);
    }

    @Override
    public String toString() {
        return "Block{statements=" + statements + "}";
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='block'>\n");
        for (AstNode stmt : statements) {
            sb.append(stmt.generate()).append("\n");
        }
        sb.append("</div>");
        return sb.toString();
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        for (AstNode stmt : statements) {
            sb.append("  ").append(stmt.generateJs()).append("\n");
        }
        sb.append("}");
        return sb.toString();
    }
    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(".block {\n    /* block styles */\n}\n\n");
        for (AstNode stmt : statements) {
            sb.append(stmt.generateCss()).append("\n");
        }
        return sb.toString();
    }

}
