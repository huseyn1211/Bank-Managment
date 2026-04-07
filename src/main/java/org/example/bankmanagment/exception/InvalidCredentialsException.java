package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.example.bankmanagment.util.ErrorMessages;
import org.springframework.http.HttpStatus;

public class InvalidCredentialsException extends BaseException {

    public InvalidCredentialsException() {
        super(
                ErrorMessages.INVALID_CREDENTIALS,
                AppConstants.ERROR_INVALID_CREDENTIALS,
                HttpStatus.UNAUTHORIZED
        );
    }

    public InvalidCredentialsException(String message) {
        super(
                message,
                AppConstants.ERROR_INVALID_CREDENTIALS,
                HttpStatus.UNAUTHORIZED
        );
    }
}