import Antlr.Fileparser;
import Antlr.FileparserBaseVisitor;

import java.util.Set;

public class DeclarationCollector extends FileparserBaseVisitor<Void> {
    private final Set<String> identifiers;

    public DeclarationCollector(Set<String> identifiers) {
        this.identifiers = identifiers;
    }

    @Override
    public Void visitConstDeclaration(Fileparser.ConstDeclarationContext ctx) {
        identifiers.add(ctx.IDENTIFIER().getText());
        return null;
    }

    @Override
    public Void visitAssignStatement(Fileparser.AssignStatementContext ctx) {
        identifiers.add(ctx.IDENTIFIER().getText());
        return null;
    }

    @Override
    public Void visitThisAssignStatement(Fileparser.ThisAssignStatementContext ctx) {
        identifiers.add(ctx.IDENTIFIER().getText());
        return null;
    }
}
