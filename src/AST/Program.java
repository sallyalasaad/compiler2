package AST;

import java.util.List;

public class Program implements AstNode {
    public List<AstNode> topLevelItems;

    public Program(List<AstNode> topLevelItems) {
        this.topLevelItems = topLevelItems;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitProgram(this);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Program:\n");
        for (AstNode item : topLevelItems) {
            sb.append("  ").append(item.toString()).append("\n");
        }
        return sb.toString();
    }
    public String generate() {
        StringBuilder sb = new StringBuilder();
        for (AstNode item : topLevelItems) {
            sb.append(item.generate()).append("\n");
        }
        return sb.toString();
    }

    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        for (AstNode item : topLevelItems) {

            sb.append(item.generateJs()).append("\n");
        }
        return sb.toString();
    }
    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        for (AstNode item : topLevelItems) {
            sb.append(item.generateCss()).append("\n");
        }
        return sb.toString();
    }



}
