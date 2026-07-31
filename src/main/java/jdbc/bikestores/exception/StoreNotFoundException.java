package jdbc.bikestores.exception;

public class StoreNotFoundException extends Exception {
    public StoreNotFoundException() {
        super("Store not found.");
    }

    public StoreNotFoundException(String message) {
        super(message);
    }
}
