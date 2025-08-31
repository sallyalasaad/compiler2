package AST;

public interface AstNode {
    <T> T accept(AstVisitor<T> visitor);
    String generate();
    String generateJs();
    String generateCss();
}

