package com.nexium.nexium.dto;

import java.util.List;

// Represents the body of the POST request that Brevo receives.
public record BrevoEmailRequest(

        // Sender information.
        Sender sender,

        // List of recipients.
        List<Recipient> to,

        // Subject of the email.
        String subject,

        // HTML content of the email.
        String htmlContent

) {

    // Represents the sender of the email.
    public record Sender(
            String name,
            String email
    ) {}

    // Represents each recipient.
    public record Recipient(
            String email,
            String name
    ) {}
}
