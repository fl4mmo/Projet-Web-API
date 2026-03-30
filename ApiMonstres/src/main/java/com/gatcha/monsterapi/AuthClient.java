package com.gatcha.monsterapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class AuthClient {
    private final WebClient webClient;
    private final String validatePath;
    private final String headerName;
    private final boolean bearer;

    public AuthClient(
            @Value("${auth.base-url}") String baseUrl,
            @Value("${auth.validate-path}") String validatePath,
            @Value("${auth.header-name}") String headerName,
            @Value("${auth.bearer}") boolean bearer
    ) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
        this.validatePath = validatePath;
        this.headerName = headerName;
        this.bearer = bearer;
    }

    public String validateAndGetUsername(String rawToken) {
        if (rawToken == null || rawToken.isBlank()) throw new Unauthorized("Missing token");

        String headerValue = rawToken;
        if (bearer && !rawToken.toLowerCase().startsWith("bearer ")) {
            headerValue = "Bearer " + rawToken;
        }

        try {
            ValidateResponse resp = webClient.post()
                    .uri(validatePath)
                    .header(headerName, headerValue)
                    .retrieve()
                    .bodyToMono(ValidateResponse.class)
                    .block();

            if (resp == null || resp.username == null || resp.username.isBlank()) {
                throw new Unauthorized("Invalid token");
            }
            return resp.username;
        } catch (WebClientResponseException e) {
            throw new Unauthorized("Invalid token");
        }
    }

    public static class ValidateResponse { public String username; }
    public static class Unauthorized extends RuntimeException { public Unauthorized(String m){super(m);} }
}
