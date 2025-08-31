package AST;

public class TermNumber implements Term {
    public final String number;
    public final String unit;

    public TermNumber(String number, String unit) {
        this.number = number;
        this.unit = unit;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTermNumber(this);
    }

    @Override
    public String toString() {
        return number + (unit != null ? unit : "");
    }

    public String generate() {
        return "<span class='term-number'>" + number + (unit != null ? unit : "") + "</span>";
    }


    public String generateJs() {

        if (unit != null && !unit.isEmpty()) {
            return "\"" + number + unit + "\"";
        } else {
            return number;
        }
    }
    public String generateCss() {
        return number + (unit != null ? unit : "");
    }
}