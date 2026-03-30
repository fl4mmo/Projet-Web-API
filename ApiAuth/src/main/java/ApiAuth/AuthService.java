package ApiAuth;

import ApiAuth.dto.LoginRequest;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class AuthService {

    private final UserCredentialRepository users;
    private final AuthTokenRepository tokens;
    private final AesService aesService;

    public AuthService(UserCredentialRepository users,
                       AuthTokenRepository tokens,
                       AesService aesService) {
        this.users = users;
        this.tokens = tokens;
        this.aesService = aesService;
    }

    public String login(LoginRequest request) {
        if (request.getUsername() == null || request.getUsername().isBlank()
                || request.getPassword() == null || request.getPassword().isBlank()) {
            throw new BadRequest("username and password are required");
        }

        UserCredential user = users.findById(request.getUsername())
                .orElseThrow(() -> new Unauthorized("Invalid credentials"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new Unauthorized("Invalid credentials");
        }

        String payload = request.getUsername() + "-" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy/MM/dd-HH:mm:ss"));

        String token = aesService.encrypt(payload);
        tokens.save(new AuthToken(token, request.getUsername(), Instant.now().plusSeconds(3600)));

        return token;
    }

    public String validate(String authorizationHeader) {
        if (authorizationHeader == null || authorizationHeader.isBlank()) {
            throw new Unauthorized("Missing token");
        }

        String token = authorizationHeader.toLowerCase().startsWith("bearer ")
                ? authorizationHeader.substring(7).trim()
                : authorizationHeader.trim();

        AuthToken stored = tokens.findById(token)
                .orElseThrow(() -> new Unauthorized("Invalid token"));

        if (stored.getExpiresAt().isBefore(Instant.now())) {
            throw new Unauthorized("Token expired");
        }

        String decrypted = aesService.decrypt(token);
        if (!decrypted.startsWith(stored.getUsername() + "-")) {
            throw new Unauthorized("Invalid token");
        }

        stored.setExpiresAt(Instant.now().plusSeconds(3600));
        tokens.save(stored);

        return stored.getUsername();
    }
    public void register(String username, String password) {
        if (username == null || username.isBlank()) {
            throw new BadRequest("username is required");
        }
        if (password == null || password.isBlank()) {
            throw new BadRequest("password is required");
        }
        if (users.existsById(username)) {
            throw new BadRequest("User already exists");
        }

        users.save(new UserCredential(username, password));
    }

    public static class Unauthorized extends RuntimeException {
        public Unauthorized(String message) { super(message); }
    }

    public static class BadRequest extends RuntimeException {
        public BadRequest(String message) { super(message); }
    }
}