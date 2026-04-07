package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.example.bankmanagment.util.ErrorMessages;
import org.springframework.http.HttpStatus;

public class InvalidAmountException extends BaseException {

    public InvalidAmountException() {
        super(
                ErrorMessages.INVALID_AMOUNT,
                AppConstants.ERROR_INVALID_AMOUNT,
                HttpStatus.BAD_REQUEST
        );
    }

    public InvalidAmountException(String message) {
        super(
                message,
                AppConstants.ERROR_INVALID_AMOUNT,
                HttpStatus.BAD_REQUEST
        );
    }
}
