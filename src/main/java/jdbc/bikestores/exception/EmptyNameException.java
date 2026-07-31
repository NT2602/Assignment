package jdbc.bikestores.exception;

public class EmptyNameException extends Exception {

    public EmptyNameException() {
        super("Name cannot be empty.");
    }

    public EmptyNameException(String message) {
        super(message);
    }
}
