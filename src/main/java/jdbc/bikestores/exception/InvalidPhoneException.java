package jdbc.bikestores.exception;

public class InvalidPhoneException extends Exception {
    public InvalidPhoneException() {
        super("Invalid phone number.");
    }

    public InvalidPhoneException(String message) {
        super(message);
    }
}
