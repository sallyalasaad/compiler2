package AST;

public class StyleProperty implements ComponentProperty {
    public Stylesheet stylesheet;

    public StyleProperty(Stylesheet stylesheet) {
        this.stylesheet = stylesheet;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitStyleProperty(this);
    }

    @Override
    public String toString() {
        return "Styles: " + stylesheet;
    }


    public String generate() {

        return stylesheet != null
                ? "<style>\n" + stylesheet.generate() + "\n</style>"
                : "";
    }

    public String generateJs() {
        if (stylesheet == null) {
            return "// empty style property";
        }


        return "(() => {\n" +
                "  const style = document.createElement(\"style\");\n" +
                "  style.textContent = " + stylesheet.generateJs() + ";\n" +
                "  document.head.appendChild(style);\n" +
                "  return style;\n" +
                "})()";
    }

    public String generateCss() {
        return stylesheet != null ? stylesheet.generateCss() : "";
    }
}
