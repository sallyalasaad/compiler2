package AST;

public class RouterLinkButtonAttribute implements ButtonAttribute {
    public String value;

    public RouterLinkButtonAttribute(String value) {
        this.value = value;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitRouterLinkButtonAttribute(this);
    }

    @Override
    public String toString() {
        return "[routerLink]=\"" + value + "\"";
    }

    public String generate() {
        return "[routerLink]=\"" + value + "\"";
    }
    public String generateJs() {
        return "routerLink: \"" + value + "\"";
    }

    @Override
    public char[] getName() {
        return new char[0];
    }

    @Override
    public char[] getValue() {
        return new char[0];
    }


    public String generateCss() {

        return "/* [routerLink]=\"" + value + "\" */";
    }

}
