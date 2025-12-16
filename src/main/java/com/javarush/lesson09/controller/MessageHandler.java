package com.javarush.lesson09.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.javarush.lesson09.model.Message;
import com.javarush.lesson09.service.MessageService;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;

public class MessageHandler extends BaseHandler {
    private final MessageService messageService;

    private final ObjectMapper objectMapper;

    public MessageHandler(MessageService messageService, ObjectMapper objectMapper) {
        this.messageService = messageService;
        this.objectMapper = objectMapper;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        URI requestURI = exchange.getRequestURI();
        String idString = requestURI.toString().replace("/messages/", "");
        switch (method) {
            case "GET" -> {
                Object resp = (idString.isEmpty())
                        ? messageService.getAll()
                        : messageService.get(Long.parseLong(idString));
                String json = objectMapper.writeValueAsString(resp);
                sendResponse(exchange, HttpURLConnection.HTTP_OK, json);
            }
            case "POST" -> {
                Message message = objectMapper.readValue(exchange.getRequestBody(), Message.class);
                messageService.post(message);
                sendResponse(exchange, HttpURLConnection.HTTP_OK, true);
            }
            case "PUT" -> {
                Message message = objectMapper.readValue(exchange.getRequestBody(), Message.class);
                messageService.put(message);
                sendResponse(exchange, HttpURLConnection.HTTP_CREATED, true);
            }
            case "DELETE" -> {
                Message message = new Message();
                message.setId(Long.parseLong(idString));
                messageService.delete(message);
                sendResponse(exchange, HttpURLConnection.HTTP_NO_CONTENT, true);
            }
            default -> sendResponse(exchange, 404, true);
        }


    }

}
