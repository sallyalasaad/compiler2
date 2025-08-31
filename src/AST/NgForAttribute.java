package AST;

public class NgForAttribute implements Attribute ,Generatable{
    public String value;

    public NgForAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNgForAttribute(this);
    }

    @Override
    public String toString() {
        return "*ngFor=\"" + value + "\"";
    }
    public String generate() {
        return " *ngFor=\"" + value + "\"";
    }

    public String generateJs() {
        if (value == null || value.isEmpty() || !value.contains(" of ")) {
            return "// invalid ngFor attribute";
        }

        String[] parts = value.split(" of ");
        String item = parts[0].trim();
        String collection = parts[1].trim();


        return "for (let " + item + " of " + collection + ") {\n    // create element here\n}";
    }

    public String generateCss() {
        return "[ng-for=\"" + value + "\"] { /* repeat styling */ }";
    }
}
