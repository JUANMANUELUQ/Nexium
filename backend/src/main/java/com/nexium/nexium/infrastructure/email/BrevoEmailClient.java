
package com.nexium.nexium.infrastructure.email;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

import com.nexium.nexium.config.BrevoProperties;
import com.nexium.nexium.dto.BrevoEmailRequest;
import com.nexium.nexium.dto.BrevoEmailResponse;

// Indicates that this class will be managed by Spring.
@Component
public class BrevoEmailClient {

    private final RestClient restClient;
    private final BrevoProperties properties;

    // Dependency injection through the constructor.
    public BrevoEmailClient(
            RestClient brevoRestClient,
            BrevoProperties properties
    ) {
        this.restClient = brevoRestClient;
        this.properties = properties;
    }

    // Sends a request to Brevo and returns the message identifier.
    public String send(BrevoEmailRequest request) {

        // Check that an API key has been configured.
        if (!StringUtils.hasText(properties.getApiKey())) {
            throw new BrevoEmailException(
                    "BREVO_API_KEY has not been configured."
            );
        }

        try {

            // Build and execute the HTTP POST request.
            BrevoEmailResponse response = restClient.post()

                    // Official Brevo endpoint.
                    .uri("/v3/smtp/email")

                    // Authentication header.
                    .header("api-key", properties.getApiKey())

                    // Indicate that we expect a JSON response.
                    .accept(MediaType.APPLICATION_JSON)

                    // Indicate that we will send JSON data.
                    .contentType(MediaType.APPLICATION_JSON)

                    // Request body.
                    .body(request)

                    // Execute the request and process the response.
                    .retrieve()

                    // Convert the received JSON into our DTO.
                    .body(BrevoEmailResponse.class);

            // Check that Brevo has returned a message identifier.
            if (response == null || !StringUtils.hasText(response.messageId())) {
                throw new BrevoEmailException(
                        "Brevo did not return a message identifier."
                );
            }

            // Return the email identifier.
            return response.messageId();

        } catch (RestClientResponseException exception) {

            // HTTP error: authentication, bad request,
            // provider limits, or server errors.
            throw new BrevoEmailException(
                    "Brevo responded with HTTP status code "
                            + exception.getStatusCode().value()
                            + ". Check the credentials, sender information, "
                            + "and email details.",
                    exception
            );

        } catch (ResourceAccessException exception) {

            // Connection error with the external service.
            throw new BrevoEmailException(
                    "Unable to establish communication with Brevo. "
                            + "Check the HTTPS connection.",
                    exception
            );
        }
    }
}
