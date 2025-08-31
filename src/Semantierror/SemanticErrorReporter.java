
package Semantierror;

import java.util.ArrayList;
import java.util.List;

public class SemanticErrorReporter {
    private final List<SemanticError> errors = new ArrayList<>();

    public void reportError(String message) {
        errors.add(new SemanticError(message));
    }

    public boolean hasErrors() {
        return !errors.isEmpty();
    }

    public List<SemanticError> getErrors() {
        return errors;
    }

    public void printErrors() {
        for (SemanticError error : errors) {
            System.out.println(error);
        }
    }

}

