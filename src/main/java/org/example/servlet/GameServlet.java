package org.example.servlet;

import org.example.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    private static class Location {
        private final String title;
        private final String description;
        private final Map<String, String> actions;
        private final String image;

        public Location(String title, String description, String image) {
            this.title = title;
            this.description = description;
            this.actions = new HashMap<>();
            this.image = image;
        }

        public void addAction(String actionText, String targetLocationId) {
            this.actions.put(actionText, targetLocationId);
        }

        public String getTitle() { return title; }
        public String getDescription() { return description; }
        public Map<String, String> getActions() { return actions; }
        public String getImage() { return image; }
    }

    private final Map<String, Location> locations = new HashMap<>();

    @Override
    public void init() throws ServletException {
        initializeLocations();
    }

    private void initializeLocations() {
        // The initial location is the edge of the forest
        Location forestEdge = new Location(
                "Опушка Таинственного леса",
                "Вы стоите на опушке древнего леса. Деревья такие высокие, что их вершины теряются в облаках. " +
                        "Воздух наполнен ароматом хвои и цветущих растений. Перед вами три тропинки:\n\n" +
                        "🛤️  Левая тропинка - ведет в темную чащу\n" +
                        "🛤️  Центральная тропинка - уходит вглубь леса\n" +
                        "🛤️  Правая тропинка - ведет к реке",
                "🌲"
        );
        forestEdge.addAction("Пойти налево", "dark_thicket");
        forestEdge.addAction("Пойти прямо", "deep_forest");
        forestEdge.addAction("Пойти направо", "river");
        locations.put("start", forestEdge);

        // The Dark Thicket
        Location darkThicket = new Location(
                "Темная чаща",
                "Вы входите в темную чащу. Солнечный свет едва пробивается сквозь густые кроны деревьев. " +
                        "Вокруг царит полумрак, и вы слышите странные шепоты. Внезапно вы замечаете:\n\n" +
                        "🔦  Старый фонарь на дереве\n" +
                        "📜  Таинственный свиток на земле\n" +
                        "🔙  Путь назад к опушке",
                "🌳"
        );
        darkThicket.addAction("Взять фонарь", "lantern");
        darkThicket.addAction("Прочитать свиток", "scroll");
        darkThicket.addAction("Вернуться на опушку", "start");
        locations.put("dark_thicket", darkThicket);

        // Flashlight
        Location lantern = new Location(
                "Волшебный фонарь",
                "Вы берете старый фонарь. Вдруг он загорается мягким светом. Фонарь оказывается волшебным - " +
                        "он освещает путь и отпугивает лесных духов.\n\n" +
                        "✨ Вы получили: Волшебный фонарь\n\n" +
                        "Теперь вы можете продолжить путь или вернуться:",
                "💡"
        );
        lantern.addAction("Идти дальше с фонарем", "ancient_ruins");
        lantern.addAction("Вернуться в чащу", "dark_thicket");
        locations.put("lantern", lantern);

        // Deep Forest
        Location scroll = new Location(
                "Таинственный свиток",
                "Вы разворачиваете старый свиток. На нем написано древними рунами:\n\n" +
                        "'Трижды стукни по самому старому дереву, и путь откроется тому, кто носит свет в сердце.'\n\n" +
                        "Вы запоминаете заклинание.\n\n" +
                        "✨ Вы получили: Знание древних\n\n" +
                        "Теперь можно вернуться:",
                "📜"
        );
        scroll.addAction("Вернуться в чащу", "dark_thicket");
        locations.put("scroll", scroll);

        // Deep Forest
        Location deepForest = new Location(
                "Глубокий лес",
                "Вы идете по центральной тропинке. Лес становится все гуще. Вдруг вы слышите красивое пение. " +
                        "За деревьями вы замечаете:\n\n" +
                        "🧚  Сияющее существо\n" +
                        "🌿  Странное растение с светящимися ягодами\n" +
                        "🔙  Вернуться на опушку",
                "🌿"
        );
        deepForest.addAction("Подойти к существу", "fairy");
        deepForest.addAction("Собрать ягоды", "berries");
        deepForest.addAction("Вернуться на опушку", "start");
        locations.put("deep_forest", deepForest);

        // Fairy
        Location fairy = new Location(
                "Лесная фея",
                "Перед вами лесная фея с сияющими крыльями. Она улыбается и говорит:\n\n" +
                        "'Приветствую, путник! Я охраняю этот лес. Чтобы пройти дальше, тебе нужен ключ от древнего храма. " +
                        "Найди три волшебных предмета: свет в темноте, знание древних и дар природы.'\n\n" +
                        "Фея исчезает в сиянии света.\n\n" +
                        "Теперь вы можете продолжить путь:",
                "🧚"
        );
        fairy.addAction("Продолжить путь", "deep_forest");
        locations.put("fairy", fairy);

        // Berries
        Location berries = new Location(
                "Светящиеся ягоды",
                "Вы собираете светящиеся ягоды. Они излучают мягкий голубой свет. " +
                        "Внезапно ягоды превращаются в хрустальный амулет!\n\n" +
                        "✨ Вы получили: Амулет Лесного Света\n\n" +
                        "Этот амулет защищает вас от темных сил леса.\n\n" +
                        "Теперь можно вернуться:",
                "🍇"
        );
        berries.addAction("Вернуться в лес", "deep_forest");
        locations.put("berries", berries);

        // Ancient ruins
        Location ancientRuins = new Location(
                "Древние руины",
                "С фонарем в руке вы находите скрытый путь к древним руинам. Среди развалин " +
                        "вы находите статую с высеченными рунами.\n\n" +
                        "✨ Вы получили: Знание Древних\n\n" +
                        "Теперь можно изучить руны или вернуться:",
                "🏺"
        );
        ancientRuins.addAction("Изучить руны", "runes");
        ancientRuins.addAction("Вернуться в чащу", "dark_thicket");
        locations.put("ancient_ruins", ancientRuins);

        // The Runes
        Location runes = new Location(
                "Руны Древних",
                "Вы изучаете древние руны. Они рассказывают историю хранителей леса и " +
                        "тайну волшебного артефакта, спрятанного в глубине леса.\n\n" +
                        "✨ Теперь вы обладаете мудростью древних!\n\n" +
                        "Можно вернуться к руинам:",
                "🔣"
        );
        runes.addAction("Вернуться к руинам", "ancient_ruins");
        locations.put("runes", runes);

        // River
        Location river = new Location(
                "Лесная река",
                "Вы выходите к быстрой лесной реке. Вода кристально чистая и холодная. " +
                        "Через реку переброшен старый мост, а на другом берегу виднеется каменное строение.\n\n" +
                        "🌉  Перейти по мосту\n" +
                        "💧  Испить воды из реки\n" +
                        "🔙  Вернуться на опушку",
                "🌊"
        );
        river.addAction("Перейти по мосту", "bridge");
        river.addAction("Испить воды", "river_water");
        river.addAction("Вернуться на опушку", "start");
        locations.put("river", river);

        // River water
        Location riverWater = new Location(
                "Вода мудрости",
                "Вы пьете воду из лесной реки. Вода оказывается волшебной! " +
                        "Вы чувствуете, как к вам приходит мудрость древних. Теперь вы понимаете язык животных и растений.\n\n" +
                        "✨ Вы получили: Дар понимания природы\n\n" +
                        "Деревья шепчут вам: 'Ищи храм за мостом...'\n\n" +
                        "Теперь можно перейти мост:",
                "💧"
        );
        riverWater.addAction("Перейти мост", "bridge");
        locations.put("river_water", riverWater);

        // Bridge
        Location bridge = new Location(
                "Древний мост",
                "Вы стоите перед древним каменным мостом. На перилах вырезаны странные символы. " +
                        "Мост ведет к загадочному каменному строению.\n\n" +
                        "🏛️  Подойти к строению\n" +
                        "🔙  Вернуться к реке",
                "🌉"
        );
        bridge.addAction("Подойти к строению", "temple");
        bridge.addAction("Вернуться к реке", "river");
        locations.put("bridge", bridge);

        // Храм
        Location temple = new Location(
                "Древний храм",
                "Вы стоите перед древним храмом, покрытым мхом и плющом. Массивная каменная дверь закрыта. " +
                        "На двери три углубления необычной формы.\n\n" +
                        "🔍  Осмотреть дверь\n" +
                        "🔙  Вернуться к мосту",
                "🏛️"
        );
        temple.addAction("Осмотреть дверь", "temple_door");
        temple.addAction("Вернуться к мосту", "bridge");
        locations.put("temple", temple);

        // The Temple Door
        Location templeDoor = new Location(
                "Загадка храма",
                "Вы внимательно осматриваете дверь. Три углубления соответствуют:\n\n" +
                        "💡  Источнику света (фонарь)\n" +
                        "📜  Древнему знанию (свиток)\n" +
                        "✨  Природной магии (амулет)\n\n" +
                        "Чтобы открыть дверь, вам нужны все три артефакта!\n\n" +
                        "Проверьте свой инвентарь и вернитесь, когда соберете все предметы.",
                "🚪"
        );
        templeDoor.addAction("Попытаться открыть дверь", "victory_check");
        templeDoor.addAction("Вернуться к храму", "temple");
        locations.put("temple_door", templeDoor);

        // Victory!
        Location victory = new Location(
                "ПОБЕДА! 🏆",
                "Вы вставляете все три артефакта в углубления на двери храма. " +
                        "Дверь медленно открывается с громким скрежетом, издавая древнюю мелодию!\n\n" +
                        "Внутри вас ждет сияющий кристалл древней мудрости - источник силы всего леса!\n\n" +
                        "🌟 Кристалл излучает теплый свет и наполняет вас знанием и силой. " +
                        "Вы стали новым хранителем Таинственного леса!\n\n" +
                        "Мудрость древних теперь принадлежит вам. Лес навсегда запомнит ваше имя!",
                "🏆"
        );
        victory.addAction("Начать заново", "start");
        locations.put("victory", victory);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("auth");
            return;
        }

        User user = (User) session.getAttribute("user");
        String contextPath = request.getContextPath();

        // Game Restart Processing
        if ("restart".equals(request.getParameter("action"))) {
            System.out.println("Restarting game for user: " + user.getUsername());
            session.removeAttribute("currentLocation");
            session.removeAttribute("inventory");
            response.sendRedirect("game");
            return;
        }

        // Getting the current location
        String currentLocationId = (String) session.getAttribute("currentLocation");
        if (currentLocationId == null) {
            currentLocationId = "start";
            session.setAttribute("currentLocation", currentLocationId);
        }

        // Getting inventory
        Map<String, Boolean> inventory = (Map<String, Boolean>) session.getAttribute("inventory");
        if (inventory == null) {
            inventory = new HashMap<>();
            inventory.put("lantern", false);
            inventory.put("scroll_knowledge", false);
            inventory.put("amulet", false);
            session.setAttribute("inventory", inventory);
        }

        // Processing player actions
        String actionParam = request.getParameter("action");
        System.out.println("Action received: " + actionParam);

        if (actionParam != null && !actionParam.isEmpty() && !"restart".equals(actionParam)) {
            processAction(actionParam, currentLocationId, inventory, session);
            // Updating the current location after processing the action
            currentLocationId = (String) session.getAttribute("currentLocation");
        }

        // Displaying the game
        displayGame(response, user, contextPath, currentLocationId, inventory);
    }

    private void processAction(String action, String currentLocationId,
                               Map<String, Boolean> inventory, HttpSession session) {
        Location currentLocation = locations.get(currentLocationId);
        if (currentLocation == null) {
            System.out.println("Location not found: " + currentLocationId);
            return;
        }

        // Looking for action
        String targetLocation = currentLocation.getActions().get(action);
        if (targetLocation == null) {
            System.out.println("Action not found: " + action + " in location: " + currentLocationId);
            return;
        }

        System.out.println("Moving from " + currentLocationId + " to " + targetLocation);

        // Updating inventory
        updateInventory(targetLocation, inventory);

        // Verification of victory
        if ("victory_check".equals(targetLocation)) {
            boolean hasAllArtifacts = inventory.get("lantern") &&
                    inventory.get("scroll_knowledge") &&
                    inventory.get("amulet");
            if (hasAllArtifacts) {
                targetLocation = "victory";
                System.out.println("VICTORY! Player has all artifacts");
            } else {
                targetLocation = "temple_door";
                System.out.println("Not all artifacts. Lantern: " + inventory.get("lantern") +
                        ", Scroll: " + inventory.get("scroll_knowledge") +
                        ", Amulet: " + inventory.get("amulet"));
            }
        }

        // Saving the new state
        session.setAttribute("currentLocation", targetLocation);
        session.setAttribute("inventory", inventory);
    }

    private void updateInventory(String locationId, Map<String, Boolean> inventory) {
        switch (locationId) {
            case "lantern":
                inventory.put("lantern", true);
                System.out.println("Player got lantern");
                break;
            case "scroll":
            case "runes":
                inventory.put("scroll_knowledge", true);
                System.out.println("Player got scroll knowledge");
                break;
            case "berries":
                inventory.put("amulet", true);
                System.out.println("Player got amulet");
                break;
        }
    }

    private void displayGame(HttpServletResponse response, User user, String contextPath,
                             String currentLocationId, Map<String, Boolean> inventory) throws IOException {

        Location currentLocation = locations.get(currentLocationId);
        if (currentLocation == null) {
            currentLocation = locations.get("start");
        }

        response.setContentType("text/html;charset=UTF-8");

        StringBuilder html = new StringBuilder();
        html.append("<!DOCTYPE html>");
        html.append("<html>");
        html.append("<head>");
        html.append("    <title>Квест: Таинственный лес</title>");
        html.append("    <meta charset='UTF-8'>");
        html.append("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        html.append("    <style>");
        html.append("        body { ");
        html.append("            font-family: Arial, sans-serif; ");
        html.append("            margin: 0; ");
        html.append("            padding: 20px; ");
        html.append("            background: #1a2f1a; ");
        html.append("            color: white; ");
        html.append("            min-height: 100vh;");
        html.append("        }");
        html.append("        .container { ");
        html.append("            max-width: 800px; ");
        html.append("            margin: 0 auto; ");
        html.append("            background: #2d4a2d; ");
        html.append("            padding: 20px; ");
        html.append("            border-radius: 10px; ");
        html.append("        }");
        html.append("        .nav { ");
        html.append("            margin: 20px 0; ");
        html.append("            text-align: center;");
        html.append("        }");
        html.append("        .nav a { ");
        html.append("            display: inline-block; ");
        html.append("            margin: 5px; ");
        html.append("            padding: 10px 15px; ");
        html.append("            background: #4a7c4a; ");
        html.append("            color: white; ");
        html.append("            text-decoration: none; ");
        html.append("            border-radius: 5px; ");
        html.append("        }");
        html.append("        .location-icon { ");
        html.append("            font-size: 3em; ");
        html.append("            text-align: center; ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("        .location-title { ");
        html.append("            text-align: center; ");
        html.append("            margin-bottom: 20px; ");
        html.append("            color: #a5d6a7; ");
        html.append("        }");
        html.append("        .location-description { ");
        html.append("            background: #3a5a3a; ");
        html.append("            padding: 20px; ");
        html.append("            border-radius: 5px; ");
        html.append("            margin-bottom: 20px; ");
        html.append("            white-space: pre-line;");
        html.append("        }");
        html.append("        .actions { ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("        .action-btn { ");
        html.append("            display: block; ");
        html.append("            width: 100%; ");
        html.append("            padding: 15px; ");
        html.append("            margin: 10px 0; ");
        html.append("            background: #4caf50; ");
        html.append("            color: white; ");
        html.append("            text-decoration: none; ");
        html.append("            border: none; ");
        html.append("            border-radius: 5px; ");
        html.append("            text-align: center; ");
        html.append("            cursor: pointer;");
        html.append("        }");
        html.append("        .action-btn:hover { ");
        html.append("            background: #45a049; ");
        html.append("        }");
        html.append("        .inventory { ");
        html.append("            background: #3a5a3a; ");
        html.append("            padding: 15px; ");
        html.append("            border-radius: 5px; ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("        .artifact { ");
        html.append("            display: inline-block; ");
        html.append("            margin: 5px; ");
        html.append("            padding: 5px 10px; ");
        html.append("            background: #4a7c4a; ");
        html.append("            border-radius: 3px; ");
        html.append("        }");
        html.append("        .artifact.owned { ");
        html.append("            background: #4caf50; ");
        html.append("        }");
        html.append("        .victory { ");
        html.append("            text-align: center; ");
        html.append("            background: #4caf50; ");
        html.append("            padding: 30px; ");
        html.append("            border-radius: 10px; ");
        html.append("            margin: 20px 0; ");
        html.append("        }");
        html.append("    </style>");
        html.append("</head>");
        html.append("<body>");
        html.append("    <div class='container'>");
        html.append("        <div class='nav'>");
        html.append("            <a href='welcome'>🏠 Главная</a>");
        html.append("            <a href='game?action=restart'>🔄 Начать заново</a>");
        html.append("            <a href='logout'>🚪 Выход</a>");
        html.append("        </div>");
        html.append("        ");
        html.append("        <h1 style='text-align: center;'>🎮 Квест: Таинственный лес</h1>");
        html.append("        <p style='text-align: center;'>Игрок: " + user.getUsername() + " 👤</p>");

        if ("victory".equals(currentLocationId)) {
            html.append("        <div class='victory'>");
            html.append("            <div style='font-size: 4em;'>🏆</div>");
            html.append("            <h2>" + currentLocation.getTitle() + "</h2>");
            html.append("            <div class='location-description'>" + currentLocation.getDescription() + "</div>");
            html.append("            <a href='game?action=restart' class='action-btn'>🎮 Начать новую игру</a>");
            html.append("        </div>");
        } else {
            html.append("        <div class='location-icon'>" + currentLocation.getImage() + "</div>");
            html.append("        <div class='location-title'><h2>" + currentLocation.getTitle() + "</h2></div>");
            html.append("        <div class='location-description'>" + currentLocation.getDescription() + "</div>");

            html.append("        <div class='actions'>");
            for (Map.Entry<String, String> actionEntry : currentLocation.getActions().entrySet()) {
                String actionText = actionEntry.getKey();
                String actionUrl = "game?action=" + URLEncoder.encode(actionText, StandardCharsets.UTF_8);
                html.append("            <a href='" + actionUrl + "' class='action-btn'>" + actionText + "</a>");
            }
            html.append("        </div>");

            html.append("        <div class='inventory'>");
            html.append("            <h3>🎒 Инвентарь:</h3>");
            html.append("            <div class='artifact " + (inventory.get("lantern") ? "owned" : "") + "'>💡 Фонарь " + (inventory.get("lantern") ? "✓" : "✗") + "</div>");
            html.append("            <div class='artifact " + (inventory.get("scroll_knowledge") ? "owned" : "") + "'>📜 Знание " + (inventory.get("scroll_knowledge") ? "✓" : "✗") + "</div>");
            html.append("            <div class='artifact " + (inventory.get("amulet") ? "owned" : "") + "'>✨ Амулет " + (inventory.get("amulet") ? "✓" : "✗") + "</div>");
            html.append("        </div>");
        }

        html.append("    </div>");
        html.append("</body>");
        html.append("</html>");

        response.getWriter().print(html.toString());
    }
}