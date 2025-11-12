package ru.synergy.academy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private Map<String, String> users;

    @Override
    public void init() {
        users = new HashMap<>();
        users.put("admin", "12345");
        users.put("user", "password");
        users.put("test", "test123");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Вход</title></head><body>");
        out.println("<h2>Вход в систему</h2>");
        out.println("<form method='post' action='login'>");
        out.println("Логин: <input type='text' name='username'><br><br>");
        out.println("Пароль: <input type='password' name='password'><br><br>");
        out.println("<input type='submit' value='Войти'>");
        out.println("</form></body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (users.containsKey(username) && users.get(username).equals(password)) {
            // Создание сессии
            HttpSession session = request.getSession();
            session.setAttribute("user", username);

            // Создание cookie
            Cookie userCookie = new Cookie("username", username);
            userCookie.setMaxAge(3600);
            response.addCookie(userCookie);

            // Перенаправление
            response.sendRedirect("welcome");
        } else {
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<h3>Неверный логин или пароль</h3>");
            out.println("<a href='login'>Попробовать снова</a>");
        }
    }
}