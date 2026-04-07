package org.example.bankmanagment.util;

public final class AppConstants {

    private AppConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    // JWT Constants
    public static final String JWT_SECRET_KEY = "mySecretKey123456";
    public static final long JWT_EXPIRATION_MS = 1000 * 60 * 60; // 1 hour

    // Kafka Constants
    public static final String KAFKA_BOOTSTRAP_SERVERS = "localhost:9092";
    public static final String USER_EVENT_TOPIC = "user-login-topic";

    // Redis Constants
    public static final String REDIS_USER_KEY_PREFIX = "user:";

    // Kafka Action Types
    public static final String ACTION_REGISTER = "REGISTER";
    public static final String ACTION_LOGIN = "LOGIN";
    public static final String ACTION_LOGIN_JWT = "LOGIN_JWT";

    // Kafka Status Types
    public static final String STATUS_SUCCESS = "SUCCESS";
    public static final String STATUS_FAILED = "FAILED";

    // Error Codes
    public static final String ERROR_USER_NOT_FOUND = "USER_NOT_FOUND";
    public static final String ERROR_ACCOUNT_NOT_FOUND = "ACCOUNT_NOT_FOUND";
    public static final String ERROR_INVALID_CREDENTIALS = "INVALID_CREDENTIALS";
    public static final String ERROR_INSUFFICIENT_BALANCE = "INSUFFICIENT_BALANCE";
    public static final String ERROR_INVALID_AMOUNT = "INVALID_AMOUNT";
    public static final String ERROR_UNAUTHORIZED_ACCESS = "UNAUTHORIZED_ACCESS";
    public static final String ERROR_VALIDATION_FAILED = "VALIDATION_FAILED";
    public static final String ERROR_INTERNAL = "INTERNAL_ERROR";
}
