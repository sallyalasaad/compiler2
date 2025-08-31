package AST;

import java.util.List;
import java.util.stream.Collectors;

public class FunctionCall implements Term {
    public final String name;
    public final List<Term> arguments;

    public FunctionCall(String name, List<Term> arguments) {
        this.name = name;
        this.arguments = arguments;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitFunctionCall(this);
    }

    @Override
    public String toString() {
        return name + "(" + String.join(", ", arguments.stream().map(Object::toString).toList()) + ")";
    }
    public String generate() {
        String args = arguments.stream().map(Term::generate).collect(Collectors.joining(", "));
        return "<span class='function-call'>" + name + "(" + args + ")</span>";
    }


    public String generateJs() {
        String args = arguments.stream()
                .map(Term::generateJs)
                .collect(Collectors.joining(", "));
        return name + "(" + args + ")";
    }
    public String generateCss() {
        return "/* FunctionCall: " + name + " */";
    }

}
