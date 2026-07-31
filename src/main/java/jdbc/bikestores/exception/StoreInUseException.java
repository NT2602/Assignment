package jdbc.bikestores.exception;

public class StoreInUseException extends Exception {
    public StoreInUseException() {
        super("Cannot delete store because it is linked to staff, stock, or orders.");
    }

    public StoreInUseException(String message) {
        super(message);
    }
}
