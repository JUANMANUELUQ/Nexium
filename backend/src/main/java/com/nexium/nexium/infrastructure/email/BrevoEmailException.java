
package com.nexium.nexium.infrastructure.email;

// Custom exception for communication errors with Brevo.
public class BrevoEmailException extends RuntimeException {

    public BrevoEmailException(String message) {
        super(message);
    }

    public BrevoEmailException(String message, Throwable cause) {
        super(message, cause);
    }
}
