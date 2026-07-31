package jdbc.bikestores.exception;

public class DuplicateStoreException extends Exception {
    public DuplicateStoreException() {
        super("Store already exists.");
    }

    public DuplicateStoreException(String message) {
        super(message);
    }
}
