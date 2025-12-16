package com.javarush.lesson09;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.javarush.lesson09.controller.BaseHandler;
import com.javarush.lesson09.controller.IndexHandler;
import com.javarush.lesson09.controller.MessageHandler;
import com.javarush.lesson09.repository.MessageRepository;
import com.javarush.lesson09.service.MessageService;
import com.sun.net.httpserver.HttpServer;

public class ChatServer {

    public static final int PORT = 1234;

    public static void main(String[] args) throws IOException {

        InetSocketAddress inetSocketAddress = new InetSocketAddress(PORT);
        HttpServer server = HttpServer.create(inetSocketAddress, 0);
        ObjectMapper objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        Map<String, BaseHandler> handlers = Map.of(
                "/", new IndexHandler(),
                "/messages/", new MessageHandler(new MessageService(new MessageRepository()), objectMapper)
        );
        handlers.forEach(server::createContext);

        System.out.println("Server started on http://localhost:" + PORT);

        server.start();
    }

}
