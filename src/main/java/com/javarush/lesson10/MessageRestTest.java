package com.javarush.lesson10;

import com.fasterxml.jackson.core.type.TypeReference;
import com.javarush.lesson09.model.Message;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

public class MessageRestTest extends BaseTest {
    @Test
    @DisplayName("When get all messages Then messages count more zero")
    void whenGetAllMessagesThenMessagesCountMoreZero() throws IOException, InterruptedException {
        HttpRequest getAllReq = HttpRequest.newBuilder()
                .uri(URI.create(ROOT + "/messages/"))
                .GET()
                .build();
        HttpResponse<String> allResp = httpClient.send(
                getAllReq,
                HttpResponse.BodyHandlers.ofString()
        );
        Assertions.assertEquals(HttpURLConnection.HTTP_OK, allResp.statusCode());
        String body = allResp.body();
        Map<Integer, Message> messages = mapper.readValue(
                body,
                new TypeReference<Map<Integer, Message>>() {
                }
        );
        Assertions.assertFalse(messages.isEmpty());
    }

    @Test
    @DisplayName("When get one message Then id equals one")
    void whenGetOneMessageThenIdEqualsOne() throws IOException, InterruptedException {
        HttpRequest getAllReq = HttpRequest.newBuilder()
                .uri(URI.create(ROOT + "/messages/1"))
                .GET()
                .build();
        HttpResponse<String> oneMessageResp = httpClient.send(
                getAllReq,
                HttpResponse.BodyHandlers.ofString()
        );
        Assertions.assertEquals(HttpURLConnection.HTTP_OK, oneMessageResp.statusCode());
        String body = oneMessageResp.body();
        Message messages = mapper.readValue(
                body,
                Message.class
        );
        Assertions.assertEquals(1L, messages.getId());
        Assertions.assertEquals("Ivan", messages.getAuthor());
    }

    @Test
    @DisplayName("When send new message Then id more one")
    void whenSendNewMessageThenIdMoreOne() throws IOException, InterruptedException {
        Message message = new Message();
        message.setAuthor("Test");
        message.setText("Test text");

        HttpRequest getAllReq = HttpRequest.newBuilder()
                .uri(URI.create(ROOT + "/messages/"))
                .POST(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(message)))
                .build();
        HttpResponse<String> oneMessageResp = httpClient.send(
                getAllReq,
                HttpResponse.BodyHandlers.ofString()
        );
        Assertions.assertEquals(HttpURLConnection.HTTP_OK, oneMessageResp.statusCode());

    }

    @Test
    @DisplayName("When send modified message Then id more one")
    void whenSendModifiedMessageThenIdMoreOne() throws IOException, InterruptedException {
        Message message = new Message();
        message.setId(1L);
        message.setAuthor("Test");
        message.setText("Test text");

        HttpRequest getAllReq = HttpRequest.newBuilder()
                .uri(URI.create(ROOT + "/messages/"))
                .PUT(HttpRequest.BodyPublishers.ofString(mapper.writeValueAsString(message)))
                .build();
        HttpResponse<String> oneMessageResp = httpClient.send(
                getAllReq,
                HttpResponse.BodyHandlers.ofString()
        );
        Assertions.assertEquals(HttpURLConnection.HTTP_CREATED, oneMessageResp.statusCode());
        Assertions.assertEquals("true", oneMessageResp.body());
    }

    @Test
    @DisplayName("When delete one message then status no content")
    void whenDeleteOneMessageThenStatusNoContent() throws IOException, InterruptedException {

        HttpRequest getAllReq = HttpRequest.newBuilder()
                .uri(URI.create(ROOT + "/messages/1"))
                .DELETE()
                .build();
        HttpResponse<String> oneMessageResp = httpClient.send(
                getAllReq,
                HttpResponse.BodyHandlers.ofString()
        );
        Assertions.assertEquals(HttpURLConnection.HTTP_NO_CONTENT, oneMessageResp.statusCode());
    }
}
