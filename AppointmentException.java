package exception;

// Randevu ile ilgili hatalar (çakışma, geçersiz randevu vs.)
public class AppointmentException extends RuntimeException {
    public AppointmentException(String message) {
        super(message);
    }
}