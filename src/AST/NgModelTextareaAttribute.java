package AST;

public class NgModelTextareaAttribute implements Attribute {
    public String value;

    public NgModelTextareaAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNgModelTextareaAttribute(this);
    }

    @Override
    public String toString() {
        return "[(ngModel)]=\"" + value + "\"";
    }

    public String generate() {
        return " [(ngModel)]=\"" + value + "\"";
    }


    public String generateJs() {
        if (value == null || value.isEmpty()) {
            return "// invalid ngModel attribute";
        }

        return "element.value = " + value + ";\n" +
                "element.addEventListener('input', function(e) {\n" +
                "    " + value + " = e.target.value;\n" +
                "});";
    }

    // ✅ CSS
    public String generateCss() {
        return "textarea[ng-model=\"" + value + "\"] { /* styles */ }";
    }
}


