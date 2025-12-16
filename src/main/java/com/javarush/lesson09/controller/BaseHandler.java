package com.javarush.lesson09.controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;

public abstract class BaseHandler implements HttpHandler {
    protected static void sendResponse(HttpExchange exchange, int rCode, Object content) throws IOException {
        byte[] bytes = content.toString().getBytes();
        exchange.sendResponseHeaders(rCode, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.getResponseBody().close();
    }
}
