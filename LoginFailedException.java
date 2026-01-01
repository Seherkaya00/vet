package exception;

// Login başarısız olduğunda fırlatılır (checked exception)
public class LoginFailedException extends Exception {
    public LoginFailedException(String message) {
        super(message);
    }
}

