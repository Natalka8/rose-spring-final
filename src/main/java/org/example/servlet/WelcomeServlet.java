package org.example.servlet;

import org.example.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/welcome")
public class WelcomeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }

        User user = (User) session.getAttribute("user");

        response.setContentType("text/html;charset=UTF-8");

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html>");
        html.append("<head>");
        html.append("    <title>Welcome - Rose Project</title>");
        html.append("    <meta charset=\"UTF-8\">");
        html.append("    <style>");
        html.append("        body { ");
        html.append("            font-family: Arial; ");
        html.append("            background: linear-gradient(135deg, #667eea, #764ba2);");
        html.append("            margin: 0; ");
        html.append("            padding: 20px;");
        html.append("            color: white;");
        html.append("        }");
        html.append("        .container { ");
        html.append("            max-width: 800px; ");
        html.append("            margin: 0 auto; ");
        html.append("            background: white; ");
        html.append("            padding: 30px; ");
        html.append("            border-radius: 10px; ");
        html.append("            color: #333;");
        html.append("            text-align: center;");
        html.append("        }");
        html.append("        .nav { margin: 30px 0; }");
        html.append("        .nav a { ");
        html.append("            display: inline-block; ");
        html.append("            margin: 10px; ");
        html.append("            padding: 12px 25px; ");
        html.append("            background: #764ba2; ");
        html.append("            color: white; ");
        html.append("            text-decoration: none; ");
        html.append("            border-radius: 5px; ");
        html.append("        }");
        html.append("        .nav a:hover { background: #5a3790; }");
        html.append("        .user-info { ");
        html.append("            background: #f8f9fa; ");
        html.append("            padding: 20px; ");
        html.append("            border-radius: 5px; ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("    </style>");
        html.append("</head>");
        html.append("<body>");
        html.append("    <div class=\"container\">");
        html.append("        <h1>🎉 Добро пожаловать!</h1>");
        html.append("        <div class=\"user-info\">");
        html.append("            <h3>Ваш профиль:</h3>");
        html.append("            <p><strong>Имя:</strong> " + user.getUsername() + "</p>");
        html.append("            <p><strong>Уровень:</strong> " + user.getLevel() + "</p>");
        html.append("            <p><strong>Здоровье:</strong> " + user.getHealth() + "</p>");
        html.append("            <p><strong>Золото:</strong> " + user.getGold() + "</p>");
        html.append("        </div>");
        html.append("        <div class=\"nav\">");
        html.append("            <a href=\"dashboard\">📊 Панель управления</a>");
        html.append("            <a href=\"game\">🎮 Начать игру</a>");
        html.append("            <a href=\"stats\">📈 Статистика</a>");
        html.append("            <a href=\"logout\">🚪 Выйти</a>");
        html.append("        </div>");
        html.append("    </div>");
        html.append("</body>");
        html.append("</html>");

        response.getWriter().println(html.toString());
    }
}