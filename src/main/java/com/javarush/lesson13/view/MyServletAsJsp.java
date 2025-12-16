package com.javarush.lesson13.view;

import com.javarush.lesson13.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/hello.mysp")
public class MyServletAsJsp extends HttpServlet {


    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        resp.setCharacterEncoding("UTF-8");
        PrintWriter writer = resp.getWriter();
        User user = (User)req.getAttribute("user");
        String htmlTemplate = getHtmlPage();
        String html = htmlTemplate.formatted(user.getLogin(), user.getPassword());
        writer.println(html);
        writer.flush();
    }

    private String getHtmlPage() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Title</title>
                </head>
                <body>
                <form method='post' action='/'>
                    <input type="text" value="%s" name="login">
                    <input type="password" value="%s" name="password">
                    <input type="submit" name="send">
                </form>
                </body>
                </html>
                """;
    }
}
