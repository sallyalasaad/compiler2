package AST;

public class NgIfAttribute implements Attribute , Generatable{
    public String value;

    public NgIfAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNgIfAttribute(this);
    }

    @Override
    public String toString() {
        return "*ngIf=\"" + value + "\"";
    }

    public String generate() {
        return " *ngIf=\"" + value + "\"";
    }


    public String generateJs() {
        if (value == null || value.isEmpty()) {
            return "// invalid ngIf attribute";
        }

        return "if (" + value + ") {\n    // create or show element here\n}";
    }

    public String generateCss() {
        return "[ng-if=\"" + value + "\"] { display: block; } /* conditional */";
    }
}
