package ApiAuth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserCredentialRepository repo;

    public DataLoader(UserCredentialRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (!repo.existsById("alice")) {
            repo.save(new UserCredential("alice", "alice123"));
        }
        if (!repo.existsById("bob")) {
            repo.save(new UserCredential("bob", "bob123"));
        }
    }
}