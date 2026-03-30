package com.projet_web_api.www.apiJoueur;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class AuthClient {

    private final WebClient client;

    public AuthClient(@Value("${auth.base-url}") String baseUrl) {
        this.client = WebClient.builder().baseUrl(baseUrl).build();
    }

    public String validateAndGetUsername(String authorizationHeader) {
        try {
            ValidateResponse response = client.post()
                    .uri("/auth/validate")
                    .header("Authorization", authorizationHeader)
                    .retrieve()
                    .bodyToMono(ValidateResponse.class)
                    .block();

            if (response == null || response.username == null || response.username.isBlank()) {
                throw new Unauthorized("Invalid token");
            }
            return response.username;
        } catch (WebClientResponseException e) {
            throw new Unauthorized("Invalid token");
        }
    }

    public static class ValidateResponse {
        public String username;
    }

    public static class Unauthorized extends RuntimeException {
        public Unauthorized(String message) {
            super(message);
        }
    }
}