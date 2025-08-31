package AST;

public class ImgElement implements Element,Generatable {
    public String src;
    public String alt;

    public ImgElement(String src, String alt) {
        this.src = src;
        this.alt = alt;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitImgElement(this);
    }

    @Override
    public String toString() {
        return "<img src='" + src + "' alt='" + alt + "'/>";
    }

    public String generate() {
        return "<img src=\"" + src + "\" alt=\"" + alt + "\"/>";
    }


    public String generateJs() {
        StringBuilder sb = new StringBuilder();
        sb.append("(() => {\n");
        sb.append("  const img = document.createElement(\"img\");\n");
        if (src != null && !src.isEmpty()) {
            sb.append("  img.setAttribute(\"src\", \"").append(src).append("\");\n");
        }
        if (alt != null && !alt.isEmpty()) {
            sb.append("  img.setAttribute(\"alt\", \"").append(alt).append("\");\n");
        }
        sb.append("  return img;\n");
        sb.append("})()");
        return sb.toString();
    }
    public String generateCss() {
        return "img { max-width: 100%; height: auto; display: block; }";
    }
}
