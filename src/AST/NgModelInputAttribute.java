

package AST;

public class NgModelInputAttribute implements Attribute {
    public String value;

    public NgModelInputAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitNgModelInputAttribute(this);
    }

    @Override
    public String toString() {
        return "[(ngModel)]=\"" + value + "\"";
    }
    public String generate() {
        return " name=\"" + value + "\"";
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
        return "input[ng-model=\"" + value + "\"] { /* styles */ }";
    }
}
