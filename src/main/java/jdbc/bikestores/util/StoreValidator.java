package jdbc.bikestores.util;

import jdbc.bikestores.exception.EmptyNameException;
import jdbc.bikestores.exception.InvalidIdException;
import jdbc.bikestores.exception.InvalidPhoneException;

public class StoreValidator {

    private static final String PHONE_REGEX =
            "^0[0-9]{9}$";

    public static void validateStoreId(Integer id)
            throws InvalidIdException {

        if (id == null || id <= 0) {
            throw new InvalidIdException(
                    "Store ID is invalid.");
        }
    }

    public static void validateName(String name)
            throws EmptyNameException {

        if (name == null ||
                name.trim().isEmpty()) {

            throw new EmptyNameException(
                    "Store name cannot be empty.");
        }
    }

    public static void validatePhone(String phone)
            throws InvalidPhoneException {

        if (phone == null ||
                !phone.matches(PHONE_REGEX)) {

            throw new InvalidPhoneException(
                    "Invalid store phone number.");
        }
    }
}
