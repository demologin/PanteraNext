package com.javarush.lesson09.controller;

import com.javarush.lesson09.ChatServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class IndexHandler extends BaseHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String requestMethod = exchange.getRequestMethod();
        if (requestMethod.equals("GET")) {
            InputStream indexData = ChatServer.class.getResourceAsStream("index.html");
            try (indexData) {
                byte[] bytes = Objects.requireNonNull(indexData).readAllBytes();
                String content = new String(bytes, StandardCharsets.UTF_8);
                int rCode = HttpURLConnection.HTTP_OK;
                sendResponse(exchange, rCode, content);
            }
        }
    }


}
