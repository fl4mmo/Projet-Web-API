package ApiInvocation;

import ApiInvocation.InvocationCatalogEntry;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class MonstersClient {
    private final WebClient webClient;
    private final String createPath;

    public MonstersClient(@Value("${services.monsters.base-url}") String baseUrl,
                          @Value("${services.monsters.create-path}") String createPath) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
        this.createPath = createPath;
    }

    public String createMonster(String authHeader, InvocationCatalogEntry templateSnapshot) {
        try {
            CreateMonsterResponse resp = webClient.post()
                    .uri(createPath)
                    .header("Authorization", authHeader)
                    .bodyValue(templateSnapshot) // Envoie element + stats + skills
                    .retrieve()
                    .bodyToMono(CreateMonsterResponse.class)
                    .block();

            if (resp == null || resp.id == null || resp.id.isBlank())
                throw new RuntimeException("Monsters API: missing id");
            return resp.id;
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Monsters API error: " + e.getStatusCode());
        }
    }

    public static class CreateMonsterResponse { public String id; }
}