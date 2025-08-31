package AST;

import java.util.List;
import java.util.stream.Collectors;

public class Stylesheet implements AstNode {
    public List<Rule> rules;

    public Stylesheet(List<Rule> rules) {
        this.rules = rules;
    }

    @Override
    public <T> T accept(AstVisitor<T> visitor) {
        return visitor.visitStylesheet(this);
    }

    @Override
    public String toString() {
        return "Stylesheet{" + "rules=" + rules + '}';
    }

    public String generate() {
        String rulesStr = rules.stream()
                .map(Rule::generate)
                .collect(Collectors.joining("\n"));
        return  "\nStyle" + rulesStr ;
    }


    public String generateJs() {
        if (rules == null || rules.isEmpty()) {
            return "";
        }
        return rules.stream()
                .map(rule -> rule.generateJs())
                .collect(Collectors.joining("\n"));
    }

    public String generateCss() {
        if (rules == null || rules.isEmpty()) {
            return "";
        }
        return rules.stream()
                .map(rule -> rule.generateCss())
                .collect(Collectors.joining("\n"));
    }

}
