package jdbc.bikestores.exception;

public class DuplicateStaffException  extends Exception {
    public DuplicateStaffException() {
        super("Staff information already exists.");
    }

    public DuplicateStaffException(String message) {
        super(message);
    }
}
