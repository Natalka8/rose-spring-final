package org.example.servlet;

import org.example.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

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
        html.append("    <title>Dashboard - Rose Project</title>");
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
        html.append("            max-width: 1000px; ");
        html.append("            margin: 0 auto; ");
        html.append("            background: white; ");
        html.append("            padding: 30px; ");
        html.append("            border-radius: 10px; ");
        html.append("            color: #333;");
        html.append("        }");
        html.append("        .nav { margin: 20px 0; text-align: center; }");
        html.append("        .nav a { ");
        html.append("            display: inline-block; ");
        html.append("            margin: 10px; ");
        html.append("            padding: 10px 20px; ");
        html.append("            background: #764ba2; ");
        html.append("            color: white; ");
        html.append("            text-decoration: none; ");
        html.append("            border-radius: 5px; ");
        html.append("        }");
        html.append("        .stats-grid { ");
        html.append("            display: grid; ");
        html.append("            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); ");
        html.append("            gap: 20px; ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("        .stat-card { ");
        html.append("            background: #e3f2fd; ");
        html.append("            padding: 20px; ");
        html.append("            border-radius: 5px; ");
        html.append("            text-align: center;");
        html.append("            border-left: 4px solid #2196f3;");
        html.append("        }");
        html.append("    </style>");
        html.append("</head>");
        html.append("<body>");
        html.append("    <div class=\"container\">");
        html.append("        <h1>📊 Панель управления</h1>");
        html.append("        <p>Добро пожаловать, <strong>" + user.getUsername() + "</strong>!</p>");
        html.append("        ");
        html.append("        <div class=\"stats-grid\">");
        html.append("            <div class=\"stat-card\">");
        html.append("                <h3>150</h3>");
        html.append("                <p>Всего пользователей</p>");
        html.append("            </div>");
        html.append("            <div class=\"stat-card\">");
        html.append("                <h3>87</h3>");
        html.append("                <p>Активных</p>");
        html.append("            </div>");
        html.append("            <div class=\"stat-card\">");
        html.append("                <h3>2,450</h3>");
        html.append("                <p>Сыграно игр</p>");
        html.append("            </div>");
        html.append("        </div>");
        html.append("        ");
        html.append("        <div class=\"nav\">");
        html.append("            <a href=\"welcome\">🏠 Главная</a>");
        html.append("            <a href=\"game\">🎮 Играть</a>");
        html.append("            <a href=\"stats\">📈 Статистика</a>");
        html.append("            <a href=\"logout\">🚪 Выйти</a>");
        html.append("        </div>");
        html.append("    </div>");
        html.append("</body>");
        html.append("</html>");

        response.getWriter().println(html.toString());
    }
}