package ApiAuth;

import ApiAuth.dto.LoginRequest;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @Test
    void login_shouldReturnToken_whenCredentialsAreValid() {
        UserCredentialRepository userRepo = mock(UserCredentialRepository.class);
        AuthTokenRepository tokenRepo = mock(AuthTokenRepository.class);
        AesService aesService = mock(AesService.class);

        when(userRepo.findById("alice"))
                .thenReturn(Optional.of(new UserCredential("alice", "alice123")));
        when(aesService.encrypt(anyString())).thenReturn("fake-token");

        AuthService service = new AuthService(userRepo, tokenRepo, aesService);

        LoginRequest req = new LoginRequest();
        req.setUsername("alice");
        req.setPassword("alice123");

        String token = service.login(req);

        assertEquals("fake-token", token);
        verify(tokenRepo, times(1)).save(any(AuthToken.class));
    }

    @Test
    void login_shouldFail_whenPasswordIsWrong() {
        UserCredentialRepository userRepo = mock(UserCredentialRepository.class);
        AuthTokenRepository tokenRepo = mock(AuthTokenRepository.class);
        AesService aesService = mock(AesService.class);

        when(userRepo.findById("alice"))
                .thenReturn(Optional.of(new UserCredential("alice", "wrong")));

        AuthService service = new AuthService(userRepo, tokenRepo, aesService);

        LoginRequest req = new LoginRequest();
        req.setUsername("alice");
        req.setPassword("alice123");

        assertThrows(AuthService.Unauthorized.class, () -> service.login(req));
    }
}