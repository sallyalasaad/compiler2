package AST;

public class IfStatement implements AstNode {
    public final AstNode condition;
    public final AstNode thenBlock;
    public final AstNode elseBlock;

    public IfStatement(AstNode condition, AstNode thenBlock, AstNode elseBlock) {
        this.condition = condition;
        this.thenBlock = thenBlock;
        this.elseBlock = elseBlock;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitIfStatement(this);
    }

    @Override
    public String toString() {
        return "IfStatement{" +
                "condition=" + condition +
                ", thenBlock=" + thenBlock +
                ", elseBlock=" + elseBlock +
                '}';
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='if-statement'>\n");
        sb.append("<div class='condition'>").append(condition.generate()).append("</div>\n");
        sb.append("<div class='then-block'>").append(thenBlock.generate()).append("</div>\n");
        if (elseBlock != null) {
            sb.append("<div class='else-block'>").append(elseBlock.generate()).append("</div>\n");
        }
        sb.append("</div>");
        return sb.toString();
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("if (").append(condition.generateJs()).append(") {\n ");
        sb.append(thenBlock.generateJs()).append("\n");
        sb.append("}");
        if (elseBlock != null) {
            sb.append(" else ").append(elseBlock.generateJs()).append("\n");
        }
        return sb.toString();
    }

    public String generateCss() {
        StringBuilder sb = new StringBuilder();
        sb.append(".if-statement { display: block; margin: 10px 0; }\n");
        sb.append(".if-statement .condition { font-weight: bold; }\n");
        sb.append(".if-statement .then-block { color: green; }\n");
        sb.append(".if-statement .else-block { color: red; }\n");
        return sb.toString();
    }

}
