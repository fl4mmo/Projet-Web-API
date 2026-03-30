package ApiInvocation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Component
public class PlayersClient {

    private final WebClient webClient;
    private final String addMonsterPath;

    public PlayersClient(@Value("${services.players.base-url}") String baseUrl,
                         @Value("${services.players.add-monster-path}") String addMonsterPath) {
        this.webClient = WebClient.builder().baseUrl(baseUrl).build();
        this.addMonsterPath = addMonsterPath;
    }

    public void addMonsterToPlayer(String authHeader, String monsterId) {
        try {
            webClient.post()
                    .uri(addMonsterPath)
                    .header("Authorization", authHeader)
                    .bodyValue(new AddMonsterRequest(monsterId))
                    .retrieve()
                    .bodyToMono(Void.class)
                    .block();
        } catch (WebClientResponseException e) {
            throw new RuntimeException("Players API error: " + e.getStatusCode());
        }
    }

    public record AddMonsterRequest(String monsterId) {}
}
