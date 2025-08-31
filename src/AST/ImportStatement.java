package AST;

import java.util.List;
import java.util.stream.Collectors;

public class ImportStatement implements AstNode {
    public List<String> identifiers;
    public String from;

    public ImportStatement(List<String> identifiers, String from) {
        this.identifiers = identifiers;
        this.from = from;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitImportStatement(this);
    }
    @Override
    public String toString() {
        return "Import: " + identifiers + " from '" + from + "'";
    }

    public String generate() {
        if (identifiers == null || identifiers.isEmpty() || from == null) {
            return "<span class='import-empty'>import statement incomplete</span>";
        }
        String ids = identifiers.stream()
                .collect(Collectors.joining(", "));
        return "<div class='import-statement'>import " + ids + " from '" + from + "'</div>";
    }

    public String generateJs() {
        if (identifiers == null || identifiers.isEmpty() || from == null) {
            return "// invalid import statement";
        }
        String ids = identifiers.stream()
                .collect(Collectors.joining(", "));
        return "import { " + ids + " } from \"" + from + "\";";
    }
    public String generateCss() {
        return ".import-statement { color: green; font-style: italic; }";
    }

}
