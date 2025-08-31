package Semantierror;

public class ImportError extends SemanticError {

    public ImportError(String message, int lineNumber) {
        super(message + " at line " + lineNumber);
    }
}