package jdbc.bikestores.util;

import jdbc.bikestores.exception.*;

public class StaffValidator {
    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private static final String PHONE_REGEX =
            "^0[0-9]{9}$";

    public static void validateStaffId(Integer id)
            throws InvalidIdException {

        if (id == null || id <= 0) {
            throw new InvalidIdException(
                    "Staff ID is invalid.");
        }
    }

    public static void validateName(String name)
            throws EmptyNameException {

        if (name == null ||
                name.trim().isEmpty()) {

            throw new EmptyNameException(
                    "Staff name cannot be empty.");
        }
    }

    public static void validateEmail(String email)
            throws InvalidEmailException {

        if (email == null ||
                !email.matches(EMAIL_REGEX)) {

            throw new InvalidEmailException(
                    "Invalid staff email format.");
        }
    }

    public static void validatePhone(String phone)
            throws InvalidPhoneException {

        if (phone == null ||
                !phone.matches(PHONE_REGEX)) {

            throw new InvalidPhoneException(
                    "Invalid staff phone number.");
        }
    }
}
