package jdbc.bikestores.exception;

public class StaffNotFoundException extends Exception {
    public StaffNotFoundException() {
        super("Staff not found.");
    }

    public StaffNotFoundException(String message) {
        super(message);
    }

}
