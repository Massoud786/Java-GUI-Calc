package evaluator;

public class InvalidTokenException extends Exception {
    public InvalidTokenException() {
        this("*** Invalid Token *** :");
    }

    public InvalidTokenException(String message) {
        super(message);
    }
}
