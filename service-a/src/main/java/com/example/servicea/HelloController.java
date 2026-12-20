package com.example.servicea;

import org.springframework.boot.restclient.autoconfigure.RestClientSsl;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class HelloController {

    private final RestClient restClient;

    public HelloController(RestClient.Builder builder,
                           RestClientSsl ssl) {
        this.restClient = builder
                .baseUrl("https://service-b.example.test:8081")
                .apply(ssl.fromBundle("service-a"))
                .build();
    }

    @GetMapping("/hello")
    public String hello() {
        return restClient.get()
                .uri("/hello")
                .retrieve()
                .body(String.class);
    }
}
