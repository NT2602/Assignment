package jdbc.bikestores.exception;

public class InvalidEmailException extends Exception {
    public InvalidEmailException() {
        super("Invalid email format.");
    }

    public InvalidEmailException(String message) {
        super(message);
    }
}
