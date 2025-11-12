package ru.synergy.academy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Чтение cookie
        String username = null;
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("username".equals(cookie.getName())) {
                    username = cookie.getValue();
                    break;
                }
            }
        }

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Добро пожаловать</title></head><body>");
        if (username != null) {
            out.println("<h2>Добро пожаловать, " + username + "!</h2>");
        } else {
            out.println("<h2>Добро пожаловать, гость!</h2>");
        }
        out.println("<a href='userinfo'><button>Информация о пользователе</button></a><br><br>");
        out.println("<a href='login'>Выйти</a>");
        out.println("</body></html>");
    }
}