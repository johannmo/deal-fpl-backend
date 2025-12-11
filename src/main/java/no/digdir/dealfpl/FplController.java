package no.digdir.dealfpl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

@RequiredArgsConstructor
@RestController
public class FplController {

    private final FplAiService fplAiService;

    @GetMapping("/api/ai/test")
    public String test() {
        return fplAiService.testConnection();
    }

    @GetMapping("/api/fpl/analyse")
    public ResponseEntity<?> analyse(@RequestParam Integer entryId, @RequestParam Integer gameweek) {
        try {
            String response = fplAiService.analyzeTeam(entryId, gameweek);
            return ResponseEntity.ok(response);
        } catch (HttpClientErrorException.NotFound e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Entry ID " + entryId + " not found in FPL system");
        } catch (HttpClientErrorException e) {
            return ResponseEntity.status(e.getStatusCode())
                    .body("FPL API error: " + e.getMessage());
        }
    }

}

