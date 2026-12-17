package com.nexium.nexium.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

// Indicates that this class contains Spring configurations.
@Configuration(proxyBeanMethods = false)

// Enables the reading of Brevo properties.
@EnableConfigurationProperties(BrevoProperties.class)
public class BrevoConfig {

    // Registers an HTTP client as a Spring Bean.
    @Bean
    public RestClient brevoRestClient(BrevoProperties properties) {

        // We create the client indicating the base address of Brevo.
        return RestClient.create(properties.getBaseUrl());
    }
}
