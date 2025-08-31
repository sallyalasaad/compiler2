package AST;


import java.util.List;
import java.util.stream.Collectors;

public class ThisExpression implements AstNode {
    public final List<String> identifiers;
    public final List<AstNode> indexAccesses;
    public final List<List<AstNode>> arguments;

    public ThisExpression(List<String> identifiers, List<AstNode> indexAccesses, List<List<AstNode>> arguments) {
        this.identifiers = identifiers;
        this.indexAccesses = indexAccesses;
        this.arguments = arguments;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitThisExpression(this);
    }

    @Override
    public String toString() {
        return "this." + String.join(".", identifiers);
    }

    public String generate() {
        StringBuilder sb = new StringBuilder();
        sb.append("<span class='this'>this");
        if (!identifiers.isEmpty()) sb.append(".").append(String.join(".", identifiers));
        sb.append("</span>");
        return sb.toString();
    }


    @Override
    public String generateJs() {
        StringBuilder sb = new StringBuilder("this");


        if (identifiers != null && !identifiers.isEmpty()) {
            sb.append(".").append(String.join(".", identifiers));
        }


        if (indexAccesses != null && !indexAccesses.isEmpty()) {
            for (AstNode idx : indexAccesses) {
                if (idx instanceof GeneratableJs) {
                    sb.append("[").append(((GeneratableJs) idx).generateJs()).append("]");
                } else {
                    sb.append("[").append(idx.toString()).append("]");
                }
            }
        }


        if (arguments != null && !arguments.isEmpty()) {
            for (List<AstNode> callArgs : arguments) {
                String argsJs = callArgs.stream()
                        .map(a -> (a instanceof GeneratableJs)
                                ? ((GeneratableJs) a).generateJs()
                                : a.toString())
                        .collect(Collectors.joining(", "));
                sb.append("(").append(argsJs).append(")");
            }
        }

        return sb.toString();
    }

    public String generateCss() {
        StringBuilder sb = new StringBuilder("this");

        if (identifiers != null && !identifiers.isEmpty()) {
            sb.append(".").append(String.join(".", identifiers));
        }


        return sb.toString().replace("this.", ".");
    }

}