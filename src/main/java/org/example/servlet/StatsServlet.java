package org.example.servlet;

import org.example.service.StatisticsService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Map;
import org.example.entity.User;

@WebServlet("/stats")
public class StatsServlet extends HttpServlet {
    private StatisticsService statisticsService;

    @Override
    public void init() throws ServletException {
        this.statisticsService = new StatisticsService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Статистика - Rose Project</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 20px; background-color: #f5f5f5; }");
        out.println(".container { max-width: 1200px; margin: 0 auto; }");
        out.println(".stats-section { background: white; padding: 20px; margin: 10px 0; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }");
        out.println(".stat-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 15px; }");
        out.println(".stat-card { background: #f8f9fa; padding: 15px; border-radius: 6px; text-align: center; }");
        out.println(".stat-value { font-size: 24px; font-weight: bold; color: #007bff; }");
        out.println(".stat-label { color: #666; font-size: 14px; }");
        out.println("table { width: 100%; border-collapse: collapse; margin: 10px 0; }");
        out.println("th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }");
        out.println("th { background-color: #007bff; color: white; }");
        out.println("tr:hover { background-color: #f5f5f5; }");
        out.println(".victory { color: green; font-weight: bold; }");
        out.println(".defeat { color: red; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>📊 Статистика Rose Project</h1>");

        if (action == null || action.equals("global")) {
            showGlobalStats(out);
        } else if (action.equals("players")) {
            showTopPlayers(out);
        } else if (action.equals("sessions")) {
            showRecentSessions(out);
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    private void showGlobalStats(PrintWriter out) {
        out.println("<div class='stats-section'>");
        out.println("<h2>🌍 Глобальная статистика</h2>");

        Map<String, Object> globalStats = statisticsService.getGlobalStats();

        out.println("<div class='stat-grid'>");
        out.println("<div class='stat-card'>");
        out.println("<div class='stat-value'>" + globalStats.get("totalPlayers") + "</div>");
        out.println("<div class='stat-label'>Всего игроков</div>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<div class='stat-value'>" + globalStats.get("totalSessions") + "</div>");
        out.println("<div class='stat-label'>Всего сессий</div>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<div class='stat-value'>" + globalStats.get("victoryRate") + "%</div>");
        out.println("<div class='stat-label'>Процент побед</div>");
        out.println("</div>");

        out.println("<div class='stat-card'>");
        out.println("<div class='stat-value'>" + globalStats.get("averageDuration") + " мин</div>");
        out.println("<div class='stat-label'>Среднее время игры</div>");
        out.println("</div>");
        out.println("</div>");
        out.println("</div>");

        // Showing the top players
        showTopPlayers(out);
    }

    private void showTopPlayers(PrintWriter out) {
        out.println("<div class='stats-section'>");
        out.println("<h2>🏆 Топ игроков</h2>");

        List<Map<String, Object>> topPlayers = statisticsService.getTopPlayers(10);

        out.println("<table>");
        out.println("<tr><th>#</th><th>Игрок</th><th>Уровень</th><th>Опыт</th><th>Игр сыграно</th><th>Побед</th></tr>");

        int rank = 1;
        for (Map<String, Object> player : topPlayers) {
            out.println("<tr>");
            out.println("<td>" + rank++ + "</td>");
            out.println("<td>" + player.get("username") + "</td>");
            out.println("<td>" + player.get("level") + "</td>");
            out.println("<td>" + player.get("experience") + "</td>");
            out.println("<td>" + player.get("gamesPlayed") + "</td>");
            out.println("<td>" + player.get("victories") + "</td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("</div>");

        // Showing recent sessions
        showRecentSessions(out);
    }

    private void showRecentSessions(PrintWriter out) {
        out.println("<div class='stats-section'>");
        out.println("<h2>🎮 Последние игровые сессии</h2>");

        List<Map<String, Object>> recentSessions = statisticsService.getRecentSessions(15);

        out.println("<table>");
        out.println("<tr><th>Игрок</th><th>Игра</th><th>Счет</th><th>Результат</th><th>Длительность</th><th>Время окончания</th></tr>");

        for (Map<String, Object> session : recentSessions) {
            out.println("<tr>");
            out.println("<td>" + session.get("username") + "</td>");
            out.println("<td>" + session.get("gameType") + "</td>");
            out.println("<td>" + session.get("score") + "</td>");

            boolean victory = (Boolean) session.get("victory");
            out.println("<td class='" + (victory ? "victory" : "defeat") + "'>");
            out.println(victory ? "🏆 Победа" : "💥 Поражение");
            out.println("</td>");

            out.println("<td>" + session.get("duration") + "</td>");
            out.println("<td>" + session.get("endTime") + "</td>");
            out.println("</tr>");
        }
        out.println("</table>");
        out.println("</div>");
    }
}