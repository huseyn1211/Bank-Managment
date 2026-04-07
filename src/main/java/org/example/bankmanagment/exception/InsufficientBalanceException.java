package org.example.bankmanagment.exception;

import org.example.bankmanagment.util.AppConstants;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;

public class InsufficientBalanceException extends BaseException {

    public InsufficientBalanceException(BigDecimal available, BigDecimal required) {
        super(
                String.format("Insufficient balance. Available: %s, Required: %s", available, required),
                AppConstants.ERROR_INSUFFICIENT_BALANCE,
                HttpStatus.BAD_REQUEST
        );
    }

    public InsufficientBalanceException(String message) {
        super(
                message,
                AppConstants.ERROR_INSUFFICIENT_BALANCE,
                HttpStatus.BAD_REQUEST
        );
    }
}
