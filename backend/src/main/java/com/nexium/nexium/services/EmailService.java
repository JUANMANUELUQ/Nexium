
package com.nexium.nexium.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.nexium.nexium.config.BrevoProperties;
import com.nexium.nexium.dto.BrevoEmailRequest;
import com.nexium.nexium.infrastructure.email.BrevoEmailClient;
import com.nexium.nexium.infrastructure.email.BrevoEmailException;

// Service responsible for operations related
// to sending emails.
@Service
public class EmailService {

    private final BrevoEmailClient emailClient;
    private final BrevoProperties properties;

    // Dependency injection through the constructor.
    public EmailService(
            BrevoEmailClient emailClient,
            BrevoProperties properties
    ) {
        this.emailClient = emailClient;
        this.properties = properties;
    }

    // Sends an email with HTML content.
    public String sendHtmlEmail(
            String recipientEmail,
            String recipientName,
            String subject,
            String htmlContent
    ) {

        // Validate the required data.
        if (!StringUtils.hasText(recipientEmail)) {
            throw new IllegalArgumentException(
                    "The recipient's email address is required."
            );
        }

        if (!StringUtils.hasText(subject)) {
            throw new IllegalArgumentException(
                    "The email subject is required."
            );
        }

        if (!StringUtils.hasText(htmlContent)) {
            throw new IllegalArgumentException(
                    "The email HTML content is required."
            );
        }

        // Check that a sender email address has been configured.
        if (!StringUtils.hasText(properties.getSenderEmail())) {
            throw new BrevoEmailException(
                    "BREVO_SENDER_EMAIL has not been configured."
            );
        }

        // Create the sender information.
        BrevoEmailRequest.Sender sender =
                new BrevoEmailRequest.Sender(
                        properties.getSenderName(),
                        properties.getSenderEmail()
                );

        // Create the recipient list.
        BrevoEmailRequest.Recipient recipient =
                new BrevoEmailRequest.Recipient(
                        recipientEmail,
                        recipientName
                );

        // Build the complete request DTO.
        BrevoEmailRequest request = new BrevoEmailRequest(
                sender,
                List.of(recipient),
                subject,
                htmlContent
        );

        // Delegate the sending operation to the HTTP client.
        return emailClient.send(request);
    }

    /**
     * Sends a registration validation email to the specified recipient
     * @param recipientEmail The email address of the recipient
     * @param recipientName The name of the recipient
     * @param validationCode The validation code to include in the email
     */
    public void sendRegistrationValidationEmail(String recipientEmail,String recipientName, String validationCode) {
        String subject = "Validate your registration";
        String htmlContent = "<html><body><h1>Welcome!</h1><p>Please validate your account by typing the code: <b>" + validationCode + "</b></p></body></html>";
        sendHtmlEmail(recipientEmail, recipientName, subject, htmlContent);
    }

}
