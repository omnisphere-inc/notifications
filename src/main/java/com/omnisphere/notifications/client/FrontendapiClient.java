package com.omnisphere.notifications.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class FrontendapiClient {

    private final WebClient client = WebClient.create("http://frontend-api:8080");

    public String fetchFrontendapi(String id) {
        return client.get()
                .uri("/frontendapi/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
