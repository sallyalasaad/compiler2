package AST;

import java.util.List;
import java.util.stream.Collectors;

public class TextareaElement implements Element,Generatable {
    public List<Attribute> attributes;

    public TextareaElement(List<Attribute> attributes) {
        this.attributes = attributes;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitTextareaElement(this);
    }

    @Override
    public String toString() {
        return "<textarea " + attributes + "></textarea>";
    }



    public String generate() {
        String attrs = attributes.stream()
                .map(Attribute::toString)
                .collect(Collectors.joining(" "));
        return "<textarea " + attrs + "></textarea>";
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const textarea = document.createElement(\"textarea\");\n");

        if (attributes != null) {
            for (Attribute attr : attributes) {

                sb.append("  ").append(attr.generateJs()).append("\n");
            }
        }

        sb.append("  return textarea;\n");
        sb.append("})()");
        return sb.toString();
    }

    public String generateCss() {
        StringBuilder sb = new StringBuilder("textarea {\n");
        if (attributes != null) {
            for (Attribute attr : attributes) {
                sb.append("  ").append(attr.toString().replace("=", ": ").replace("\"", "")).append(";\n");
            }
        }
        sb.append("}");
        return sb.toString();
    }


}
