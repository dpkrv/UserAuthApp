package ru.synergy.academy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/userinfo")
public class UserInfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Информация</title></head><body>");

        if (session != null && session.getAttribute("user") != null) {
            String username = (String) session.getAttribute("user");
            out.println("<h2>Информация о пользователе</h2>");
            out.println("<p>Имя пользователя: <strong>" + username + "</strong></p>");
            out.println("<p>Сессия активна</p>");
        } else {
            out.println("<h3>Сессия не найдена. Пожалуйста, войдите в систему.</h3>");
        }

        out.println("<a href='welcome'>Назад</a>");
        out.println("</body></html>");
    }
}