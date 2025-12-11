package no.digdir.dealfpl;

import no.digdir.dealfpl.dto.BootstrapStatic;
import no.digdir.dealfpl.dto.LiveGameweek;
import no.digdir.dealfpl.dto.ManagerPicks;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class FplClient {

    private final RestClient restClient;

    public FplClient() {
        this.restClient = RestClient.builder()
                .baseUrl("https://fantasy.premierleague.com/api")
                .defaultHeader(HttpHeaders.USER_AGENT, "MyFplSpringApp/1.0")
                .build();
    }

    public BootstrapStatic getBootstrapStatic() {
        return restClient.get()
                .uri("/bootstrap-static/")
                .retrieve()
                .body(BootstrapStatic.class);
    }

    public ManagerPicks getManagerPicks(long entryId, int gw) {
        return restClient.get()
                .uri("/entry/{entryId}/event/{gw}/picks/", entryId, gw)
                .retrieve()
                .body(ManagerPicks.class);
    }

    public LiveGameweek getLiveGameweek(int gw) {
        return restClient.get()
                .uri("/event/{gw}/live/", gw)
                .retrieve()
                .body(LiveGameweek.class);
    }
}

