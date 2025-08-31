package Semantierror;

public class SemanticError {
    private final String message;

    public SemanticError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return "SemanticError: " + message;
    }
}

