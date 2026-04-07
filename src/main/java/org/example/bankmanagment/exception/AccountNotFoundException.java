package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.springframework.http.HttpStatus;

public class AccountNotFoundException extends BaseException {

    public AccountNotFoundException(String accountNumber) {
        super(
                String.format("Account not found with number: %s", accountNumber),
                AppConstants.ERROR_ACCOUNT_NOT_FOUND,
                HttpStatus.NOT_FOUND
        );
    }

    public AccountNotFoundException(String message, boolean isCustomMessage) {
        super(
                message,
                AppConstants.ERROR_ACCOUNT_NOT_FOUND,
                HttpStatus.NOT_FOUND
        );
    }
}
