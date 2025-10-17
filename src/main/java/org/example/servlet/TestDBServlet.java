package org.example.servlet;

import org.example.config.HibernateUtil;
import org.example.entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/test-db")
public class TestDBServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Тест базы данных</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 20px; background: #f5f5f5; }");
        out.println(".container { max-width: 800px; margin: 0 auto; background: white; padding: 20px; border-radius: 10px; }");
        out.println(".success { color: green; padding: 10px; background: #f0fff0; border: 1px solid green; border-radius: 5px; }");
        out.println(".error { color: red; padding: 10px; background: #fff0f0; border: 1px solid red; border-radius: 5px; }");
        out.println("table { border-collapse: collapse; width: 100%; margin: 20px 0; }");
        out.println("th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }");
        out.println("th { background-color: #f2f2f2; }");
        out.println(".nav { margin: 20px 0; text-align: center; }");
        out.println(".nav a { padding: 10px 15px; background: #764ba2; color: white; text-decoration: none; border-radius: 5px; margin: 5px; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>🧪 Тест подключения к базе данных</h1>");

        out.println("<div class='nav'>");
        out.println("<a href='welcome'>🏠 Главная</a>");
        out.println("<a href='game'>🎮 Игра</a>");
        out.println("</div>");

        try {
            // Test 1: Connecting to the database
            testConnection(out);

            // Test 2: Creating a Test User
            testCreateUser(out);

            // Test 3: User Reading
            testReadUsers(out);

        } catch (Exception e) {
            out.println("<div class='error'>");
            out.println("<h3>❌ Ошибка при тестировании БД:</h3>");
            out.println("<pre>" + e.getMessage() + "</pre>");
            out.println("</div>");
            e.printStackTrace(out);
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    private void testConnection(PrintWriter out) {
        out.println("<h2>1. Тест подключения к БД</h2>");
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            out.println("<div class='success'>");
            out.println("✅ Успешное подключение к базе данных!");
            out.println("<br>Фабрика сессий: " + (session != null ? "создана" : "не создана"));
            out.println("<br>База данных: MySQL");
            out.println("</div>");
        } catch (Exception e) {
            out.println("<div class='error'>");
            out.println("❌ Ошибка подключения: " + e.getMessage());
            out.println("</div>");
            throw new RuntimeException("Ошибка подключения к БД", e);
        }
    }

    private void testCreateUser(PrintWriter out) {
        out.println("<h2>2. Тест создания пользователя</h2>");

        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Creating a test user
            User testUser = new User("test_user_" + System.currentTimeMillis(),
                    "test@example.com", "testpass");
            testUser.setLevel(1);
            testUser.setHealth(100);
            testUser.setGold(100);
            testUser.setExperience(0);
            testUser.setGamesPlayed(0);

            session.persist(testUser);
            transaction.commit();

            out.println("<div class='success'>");
            out.println("✅ Пользователь успешно создан!");
            out.println("<br>ID: " + testUser.getId());
            out.println("<br>Имя: " + testUser.getUsername());
            out.println("<br>Email: " + testUser.getEmail());
            out.println("</div>");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            out.println("<div class='error'>");
            out.println("❌ Ошибка создания пользователя: " + e.getMessage());
            out.println("</div>");
            throw new RuntimeException("Ошибка создания пользователя", e);
        }
    }

    private void testReadUsers(PrintWriter out) {
        out.println("<h2>3. Тест чтения пользователей</h2>");

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<User> users = session.createQuery("FROM User ORDER BY id DESC", User.class)
                    .setMaxResults(10)
                    .list();

            out.println("<div class='success'>");
            out.println("✅ Найдено пользователей: " + users.size());
            out.println("</div>");

            if (!users.isEmpty()) {
                out.println("<table>");
                out.println("<tr><th>ID</th><th>Имя</th><th>Уровень</th><th>Золото</th><th>Здоровье</th><th>Опыт</th></tr>");
                for (User user : users) {
                    out.println("<tr>");
                    out.println("<td>" + user.getId() + "</td>");
                    out.println("<td>" + user.getUsername() + "</td>");
                    out.println("<td>" + user.getLevel() + "</td>");
                    out.println("<td>" + user.getGold() + "</td>");
                    out.println("<td>" + user.getHealth() + "</td>");
                    out.println("<td>" + user.getExperience() + "</td>");
                    out.println("</tr>");
                }
                out.println("</table>");
            } else {
                out.println("<p>Пока нет пользователей в базе данных</p>");
            }

        } catch (Exception e) {
            out.println("<div class='error'>");
            out.println("❌ Ошибка чтения пользователей: " + e.getMessage());
            out.println("</div>");
            throw new RuntimeException("Ошибка чтения пользователей", e);
        }
    }
}