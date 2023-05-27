package com.gpse.basis.domain.Rest;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

import static org.springframework.web.reactive.function.client.ExchangeFilterFunctions.basicAuthentication;
public class RestDoorController {

    WebClient client = WebClient.builder()
            .baseUrl("https://sesam.gp-se.de:3090")
            .filter(basicAuthentication("gpse", "0f2b1fdd633d941b"))
            .build();


    public String getDoors() {

        String resultGet = client.get()
                .uri("/api/proof/config")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        System.out.println(resultGet);

        return resultGet;

    }

    public String addDoor(String doorName, String config) {

         String resultPost = client.post()
                         .uri("/api/proof/config/" + doorName)
                         .contentType(MediaType.APPLICATION_JSON)
                         .accept(MediaType.TEXT_PLAIN)
                         .bodyValue(config)
                         .retrieve()
                         .bodyToMono(String.class)
                         .block();

        return resultPost;
    }

    public String getDoorConfig(String doorName) {

        String resultGet = client.get()
                .uri("/api/proof/config/" + doorName)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        System.out.println(resultGet);

        return resultGet;
    }
}