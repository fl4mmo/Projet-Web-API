package ApiAuth;

import ApiAuth.dto.LoginRequest;
import ApiAuth.dto.LoginResponse;
import ApiAuth.dto.ValidateResponse;
import ApiAuth.dto.RegisterRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return new LoginResponse(service.login(request));
    }

    @PostMapping("/validate")
    public ValidateResponse validate(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return new ValidateResponse(service.validate(authorization));
    }
    @PostMapping("/register")
    public void register(@RequestBody RegisterRequest request) {
        service.register(request.getUsername(), request.getPassword());
    }
}