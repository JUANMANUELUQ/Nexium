
package com.nexium.nexium.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// Binds properties starting with "brevo" 
// in application.properties to the attributes of this class.
@ConfigurationProperties(prefix = "brevo")
public class BrevoProperties {

    // Base URL of the Brevo API.
    private String baseUrl = "https://api.brevo.com";

    // Private key to authenticate requests.
    private String apiKey;

    // Name that will appear as the sender.
    private String senderName = "Nexium";

    // Verified email in Brevo.
    private String senderEmail;

    // Getters and setters necessary for Spring binding.

    public String getBaseUrl() {
        return baseUrl;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getSenderName() {
        return senderName;
    }

    public void setSenderName(String senderName) {
        this.senderName = senderName;
    }

    public String getSenderEmail() {
        return senderEmail;
    }

    public void setSenderEmail(String senderEmail) {
        this.senderEmail = senderEmail;
    }
}
