package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.example.bankmanagment.util.ErrorMessages;
import org.springframework.http.HttpStatus;

public class UnauthorizedAccessException extends BaseException {

    public UnauthorizedAccessException() {
        super(
                ErrorMessages.UNAUTHORIZED_ACCOUNT_ACCESS,
                AppConstants.ERROR_UNAUTHORIZED_ACCESS,
                HttpStatus.FORBIDDEN
        );
    }

    public UnauthorizedAccessException(String message) {
        super(
                message,
                AppConstants.ERROR_UNAUTHORIZED_ACCESS,
                HttpStatus.FORBIDDEN
        );
    }
}
