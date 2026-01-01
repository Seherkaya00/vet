package exception;

// Chip ile ilgili hatalar (Chip ID boş, hayvan null vs.)
public class ChipException extends RuntimeException {
    public ChipException(String message) {
        super(message);
    }
}
