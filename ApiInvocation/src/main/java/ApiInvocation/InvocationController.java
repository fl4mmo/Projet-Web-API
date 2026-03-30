package ApiInvocation;

import ApiInvocation.AuthClient;
import ApiInvocation.InvocationRecord;
import ApiInvocation.InvocationService;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/invocations")
public class InvocationController {

    private final AuthClient auth;
    private final InvocationService service;

    public InvocationController(AuthClient auth, InvocationService service) {
        this.auth = auth;
        this.service = service;
    }

    private String usernameFrom(String authorizationHeader) {
        String token = authorizationHeader;
        if (token != null && token.toLowerCase().startsWith("bearer ")) {
            token = token.substring("bearer ".length()).trim();
        }
        return auth.validateAndGetUsername(token);
    }

    @PostMapping("/me")
    public InvocationRecord invoke(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.invoke(usernameFrom(authorization), authorization);
    }

    @GetMapping("/me")
    public List<InvocationRecord> history(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.history(usernameFrom(authorization));
    }

    @PostMapping("/me/replay")
    public Map<String, Integer> replayMine(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        String username = usernameFrom(authorization);
        int n = service.replayMine(username, authorization);
        return Map.of("replayed", n);
    }
}
