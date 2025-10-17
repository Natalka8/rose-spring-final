<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Rose Project - Главная</title>
    <meta charset="UTF-8">
    <style>
        body {
            font-family: Arial;
            background: linear-gradient(135deg, #667eea, #764ba2);
            margin: 0;
            padding: 20px;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            color: white;
        }
        .container {
            text-align: center;
            background: rgba(255,255,255,0.95);
            padding: 40px;
            border-radius: 15px;
            color: #333;
            max-width: 500px;
        }
        .btn {
            display: inline-block;
            margin: 10px;
            padding: 15px 30px;
            background: #764ba2;
            color: white;
            text-decoration: none;
            border-radius: 8px;
        }
        .btn:hover { background: #5a3790; }
    </style>
</head>
<body>
<div class="container">
    <h1>🌹 Rose Project</h1>
    <p>Добро пожаловать в игровую платформу!</p>
    <div style="margin: 30px 0;">
        <a href="auth" class="btn">🔐 Войти в систему</a>
    </div>
</div>
</body>
</html>