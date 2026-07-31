package jdbc.bikestores.exception;

public class InvalidIdException extends Exception {
    public InvalidIdException() {
        super("Invalid ID");
    }

    public InvalidIdException(String message) {
        super(message);
    }
}
