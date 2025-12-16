package com.javarush.lesson10;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javarush.lesson09.ChatServer;
import lombok.SneakyThrows;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public abstract class BaseTest {
    public static final String ROOT = "http://localhost:1234";
    protected static ObjectMapper mapper;
    protected static HttpClient httpClient;

    @SneakyThrows
    @BeforeAll
    static void init() {
        mapper = new ObjectMapper();
        httpClient = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_1_1)
                .connectTimeout(Duration.of(2, ChronoUnit.SECONDS))
                .build();
        HttpRequest indexProbe = HttpRequest.newBuilder()
                .uri(URI.create(ROOT))
                .GET()
                .build();
        try {
            httpClient.send(indexProbe, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            ChatServer.main(new String[0]);
        }
    }
}
