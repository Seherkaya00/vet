package exception;

// Hayvan ile ilgili hatalar (yaş negatif, isim boş vs.)
public class AnimalException extends RuntimeException {
    public AnimalException(String message) {
        super(message);
    }
}
