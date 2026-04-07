package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.springframework.http.HttpStatus;

public class UserNotFoundException extends BaseException {

    public UserNotFoundException(String fin) {
        super(
                String.format("User not found with FIN: %s", fin),
                AppConstants.ERROR_USER_NOT_FOUND,
                HttpStatus.NOT_FOUND
        );
    }
}