package exception;

// Validation ile ilgili hatalar (boş alan, ID yanlış vs.)
public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
