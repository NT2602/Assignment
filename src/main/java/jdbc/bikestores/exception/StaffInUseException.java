package jdbc.bikestores.exception;

public class StaffInUseException extends Exception {
    public StaffInUseException() {
        super("Cannot delete staff because it is linked to active records.");
    }

    public StaffInUseException(String message) {
        super(message);
    }
}
