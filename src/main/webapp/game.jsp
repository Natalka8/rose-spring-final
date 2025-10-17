<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Rose Quest - Игра</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            margin: 0;
            padding: 20px;
            color: white;
            min-height: 100vh;
        }
        .game-container {
            max-width: 900px;
            margin: 0 auto;
            background: rgba(255,255,255,0.95);
            padding: 30px;
            border-radius: 15px;
            color: #333;
        }
        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
            padding-bottom: 15px;
            border-bottom: 2px solid #764ba2;
        }
        .user-info {
            background: #f8f5ff;
            padding: 15px;
            border-radius: 10px;
            margin-bottom: 20px;
        }
        .location {
            background: #e3f2fd;
            padding: 20px;
            border-radius: 10px;
            margin: 20px 0;
            text-align: center;
        }
        .actions {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 15px;
            margin: 25px 0;
        }
        .action-btn {
            background: #764ba2;
            color: white;
            padding: 15px;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s;
            text-decoration: none;
            text-align: center;
            display: block;
        }
        .action-btn:hover {
            background: #5a3790;
        }
        .inventory {
            background: #fff3e0;
            padding: 20px;
            border-radius: 10px;
            margin: 20px 0;
        }
        .logout-btn {
            background: #ff6b6b;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .message {
            background: #e8f5e8;
            color: #2e7d32;
            padding: 15px;
            border-radius: 8px;
            margin: 15px 0;
            border-left: 4px solid #4caf50;
        }
        .health-bar {
            background: #ff4444;
            height: 10px;
            border-radius: 5px;
            margin: 5px 0;
        }
        .health-fill {
            background: #4caf50;
            height: 100%;
            border-radius: 5px;
            transition: width 0.3s;
        }
        .location-icon {
            font-size: 4em;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
<div class="game-container">
    <div class="header">
        <h1>🎮 Rose Quest</h1>
        <div>
            <a href="index.jsp" style="background: #667eea; color: white; padding: 10px 20px; border-radius: 6px; text-decoration: none; margin-right: 10px;">🏠 Главная</a>
            <a href="game?action=restart" style="background: #ff9800; color: white; padding: 10px 20px; border-radius: 6px; text-decoration: none; margin-right: 10px;">🔄 Начать заново</a>
            <a href="logout" class="logout-btn">🚪 Выйти</a>
        </div>
    </div>

    <c:if test="${empty user}">
        <script>
            alert("Вы не авторизованы!");
            window.location.href = "auth";
        </script>
    </c:if>

    <div class="user-info">
        <h3>👤 Игрок: ${user.username}</h3>
        <p>
            <strong>Уровень:</strong> ${user.level} |
            <strong>Здоровье:</strong> ${user.health}/100
        </p>
        <div class="health-bar">
            <div class="health-fill" style="width: ${user.health}%"></div>
        </div>
        <p>
            <strong>Золото:</strong> ${user.gold} 🪙 |
            <strong>Опыт:</strong> ${user.experience} XP
        </p>
    </div>

    <c:if test="${not empty message}">
        <div class="message">
                ${message}
        </div>
    </c:if>

    <div class="location">
        <div class="location-icon">${currentLocation.image}</div>
        <h2>${currentLocation.title}</h2>
        <p style="white-space: pre-line;">${currentLocation.description}</p>
    </div>

    <div class="actions">
        <c:forEach var="action" items="${currentLocation.actions}">
            <a href="game?action=${action.key}" class="action-btn">${action.value}</a>
        </c:forEach>
    </div>

    <div class="inventory">
        <h3>🎒 Инвентарь:</h3>
        <c:choose>
            <c:when test="${inventory.lantern || inventory.scroll_knowledge || inventory.amulet}">
                <c:if test="${inventory.lantern}"><p>💡 Волшебный фонарь</p></c:if>
                <c:if test="${inventory.scroll_knowledge}"><p>📜 Знание древних</p></c:if>
                <c:if test="${inventory.amulet}"><p>✨ Амулет света</p></c:if>
            </c:when>
            <c:otherwise>
                <p>Инвентарь пуст</p>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>