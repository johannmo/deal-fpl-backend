package no.digdir.dealfpl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import no.digdir.dealfpl.dto.BootstrapStatic;
import no.digdir.dealfpl.dto.LiveGameweek;
import no.digdir.dealfpl.dto.ManagerPicks;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class FplAiService {

    private final FplClient fplClient;
    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public FplAiService(FplClient fplClient,
                        ChatClient.Builder chatClientBuilder,
                        ObjectMapper objectMapper) {
        this.fplClient = fplClient;
        this.chatClient = chatClientBuilder.build();
        this.objectMapper = objectMapper;
    }

    public String testConnection() {
        String testPrompt = "Respond with 'OK' if you can read this.";
        return chatClient.prompt()
                .user(testPrompt)
                .call()
                .content();
    }

    public String analyzeTeam(long entryId, int gameweek) {

        BootstrapStatic bootstrapStatic = fplClient.getBootstrapStatic();
        ManagerPicks managerPicks = fplClient.getManagerPicks(entryId, gameweek);
        LiveGameweek liveGameweek = fplClient.getLiveGameweek(gameweek);

        String bootstrapJson = toJson(bootstrapStatic);
        String picksJson = toJson(managerPicks);
        String liveJson = toJson(liveGameweek);

        String prompt = """
                Du er ein ekspert på Fantasy Premier League.
                Du får tre JSON-strukturar:
                
                1) bootstrap-static: metadata om alle spelarar, lag og posisjonar.
                2) manager-picks: laget til ein manager for gameweek %d (entryId=%d).
                3) live-gameweek: live-poeng og stats for same gameweek.
                
                Oppgåve:
                - Foreslå 2–3 konkrete bytteforslag med grunngjeving.
                
                Viktig:
                - Bruk berre data frå JSON-strukturane ovanfor.
                - Vær konkret: nemn spelarar med namn, lag og posisjon.
                
                bootstrap-static JSON:
                %s
                
                manager-picks JSON:
                %s
                
                live-gameweek JSON:
                %s
                """.formatted(gameweek, entryId, bootstrapJson, picksJson, liveJson);

        return chatClient
                .prompt(prompt)
                .call()
                .content();
    }

    private String toJson(Object value) {
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JsonProcessingException e) {
            // I ein ordentleg app bør du ha betre feilhåndtering/logging her
            throw new RuntimeException("Klarte ikkje å serialisera DTO til JSON", e);
        }
    }
}
