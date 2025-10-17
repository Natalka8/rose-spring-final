package org.example.servlet;

import org.example.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Используем "/auth" вместо "/login"
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        System.out.println("Auth attempt: " + username + "/" + password);

        if ("admin".equals(username) && "admin".equals(password)) {
            HttpSession session = request.getSession();
            User user = new User(username, username + "@game.com", password);
            user.setLevel(1);
            user.setHealth(100);
            user.setGold(100);

            session.setAttribute("user", user);
            response.sendRedirect("welcome");
        } else {
            response.sendRedirect("auth?error=true");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        showLoginPage(response, request.getParameter("error") != null);
    }

    private void showLoginPage(HttpServletResponse response, boolean hasError) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        String html = "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <title>Login - Rose Project</title>" +
                "    <meta charset=\"UTF-8\">" +
                "    <style>" +
                "        body { " +
                "            font-family: Arial; " +
                "            background: linear-gradient(135deg, #667eea, #764ba2);" +
                "            margin: 0; " +
                "            padding: 20px;" +
                "            display: flex;" +
                "            justify-content: center;" +
                "            align-items: center;" +
                "            min-height: 100vh;" +
                "            color: white;" +
                "        }" +
                "        .login-box {" +
                "            background: white;" +
                "            padding: 40px;" +
                "            border-radius: 10px;" +
                "            box-shadow: 0 0 20px rgba(0,0,0,0.3);" +
                "            color: #333;" +
                "            width: 300px;" +
                "        }" +
                "        h2 { text-align: center; color: #764ba2; }" +
                "        .form-group { margin-bottom: 20px; }" +
                "        label { display: block; margin-bottom: 5px; font-weight: bold; }" +
                "        input { " +
                "            width: 100%; " +
                "            padding: 10px; " +
                "            border: 1px solid #ddd; " +
                "            border-radius: 5px; " +
                "            box-sizing: border-box;" +
                "        }" +
                "        button { " +
                "            width: 100%; " +
                "            padding: 12px; " +
                "            background: #764ba2; " +
                "            color: white; " +
                "            border: none; " +
                "            border-radius: 5px; " +
                "            cursor: pointer;" +
                "        }" +
                "        button:hover { background: #5a3790; }" +
                "        .error { " +
                "            color: red; " +
                "            background: #ffeaea; " +
                "            padding: 10px; " +
                "            border-radius: 5px;" +
                "            margin-bottom: 20px;" +
                "            text-align: center;" +
                "        }" +
                "        .info {" +
                "            background: #e3f2fd;" +
                "            padding: 15px;" +
                "            border-radius: 5px;" +
                "            margin-top: 20px;" +
                "            font-size: 14px;" +
                "        }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class=\"login-box\">" +
                "        <h2>🔐 Вход в систему</h2>";

        if (hasError) {
            html += "        <div class='error'>Неверный логин или пароль!</div>";
        }

        html += "        <form method=\"POST\" action=\"auth\">" +
                "            <div class=\"form-group\">" +
                "                <label>Имя пользователя:</label>" +
                "                <input type=\"text\" name=\"username\" value=\"admin\" required>" +
                "            </div>" +
                "            <div class=\"form-group\">" +
                "                <label>Пароль:</label>" +
                "                <input type=\"password\" name=\"password\" value=\"admin\" required>" +
                "            </div>" +
                "            <button type=\"submit\">Войти</button>" +
                "        </form>" +
                "        <div class=\"info\">" +
                "            <strong>Тестовые данные:</strong><br>" +
                "            Логин: <strong>admin</strong><br>" +
                "            Пароль: <strong>admin</strong>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>";

        response.getWriter().println(html);
    }
}