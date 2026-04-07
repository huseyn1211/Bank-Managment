package org.example.bankmanagment.util;

public final class ErrorMessages {

    private ErrorMessages() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    // User related messages
    public static final String USER_NOT_FOUND = "User not found with FIN: %s";
    public static final String INVALID_CREDENTIALS = "FIN or password incorrect";

    // Account related messages
    public static final String ACCOUNT_NOT_FOUND = "Account not found with number: %s";
    public static final String SENDER_ACCOUNT_NOT_FOUND = "Sender account not found with number: %s";
    public static final String RECEIVER_ACCOUNT_NOT_FOUND = "Receiver account not found with number: %s";
    public static final String INSUFFICIENT_BALANCE = "Insufficient balance. Available: %s, Required: %s";
    public static final String INVALID_AMOUNT = "Amount must be positive";
    public static final String UNAUTHORIZED_ACCOUNT_ACCESS = "You are not the owner of this account";

    // Kafka messages
    public static final String USER_REGISTERED_SUCCESS = "User registered successfully";
    public static final String USER_LOGIN_SUCCESS = "User logged in successfully";
    public static final String USER_LOGIN_JWT_SUCCESS = "User logged in with JWT";
}
