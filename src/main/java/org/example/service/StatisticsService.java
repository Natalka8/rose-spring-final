package org.example.service;

import org.example.entity.GameSession;
import org.example.entity.User;
import java.time.LocalDateTime;
import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class StatisticsService {
    private final List<GameSession> gameSessions;
    private final List<User> users;

    public StatisticsService() {
        this.gameSessions = new ArrayList<>();
        this.users = new ArrayList<>();
        initializeTestData();
    }

    private void initializeTestData() {
        // Creating test users with the correct constructor
        User user1 = createUser("admin", "admin@example.com", "admin");
        User user2 = createUser("player1", "player1@example.com", "123");
        User user3 = createUser("player2", "player2@example.com", "123");

        users.addAll(Arrays.asList(user1, user2, user3));

        // Creating test gaming sessions
        LocalDateTime now = LocalDateTime.now();

        // Sessions for admin
        GameSession session1 = createGameSession(user1, "Таинственный лес",
                now.minusHours(2), now.minusHours(1).minusMinutes(45), 1500, true, true);

        GameSession session2 = createGameSession(user1, "Арена",
                now.minusDays(1), now.minusDays(1).plusMinutes(30), 800, true, false);

        // Sessions for player1
        GameSession session3 = createGameSession(user2, "Таинственный лес",
                now.minusHours(5), now.minusHours(4), 1200, true, true);

        // Sessions for player2
        GameSession session4 = createGameSession(user3, "Арена",
                now.minusHours(3), now.minusHours(2).plusMinutes(15), 950, true, true);

        // Adding an unfinished session for a change
        GameSession session5 = createGameSession(user2, "Подземелье",
                now.minusMinutes(30), null, 0, false, false);

        gameSessions.addAll(Arrays.asList(session1, session2, session3, session4, session5));
    }

    private User createUser(String username, String email, String password) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password);
        user.setLevel(1);
        user.setExperience(0);
        user.setGamesPlayed(0);
        return user;
    }

    private GameSession createGameSession(User user, String gameType, LocalDateTime startTime,
                                          LocalDateTime endTime, int score, boolean completed, boolean victory) {
        GameSession session = new GameSession();
        session.setUser(user);
        session.setGameType(gameType);
        session.setStartTime(startTime);
        session.setEndTime(endTime);
        session.setScore(score);
        session.setCompleted(completed);
        session.setVictory(victory);
        return session;
    }

    // Global statistics
    public Map<String, Object> getGlobalStats() {
        Map<String, Object> stats = new HashMap<>();

        int totalSessions = gameSessions.size();
        int completedSessions = getCompletedSessionsCount();
        int victorySessions = getVictorySessionsCount();

        double victoryRate = calculateVictoryRate(totalSessions, victorySessions);
        int totalPlayers = users.size();
        double averageDuration = calculateAverageDuration();

        stats.put("totalSessions", totalSessions);
        stats.put("completedSessions", completedSessions);
        stats.put("victorySessions", victorySessions);
        stats.put("victoryRate", roundToTwoDecimals(victoryRate));
        stats.put("totalPlayers", totalPlayers);
        stats.put("averageDuration", averageDuration);

        return stats;
    }

    private int getCompletedSessionsCount() {
        return (int) gameSessions.stream()
                .filter(GameSession::isCompleted)
                .count();
    }

    private int getVictorySessionsCount() {
        return (int) gameSessions.stream()
                .filter(GameSession::isVictory)
                .count();
    }

    private double calculateVictoryRate(int totalSessions, int victorySessions) {
        return totalSessions > 0 ? (double) victorySessions / totalSessions * 100 : 0;
    }

    private double calculateAverageDuration() {
        OptionalDouble avgDuration = gameSessions.stream()
                .filter(GameSession::isCompleted)
                .filter(session -> session.getStartTime() != null && session.getEndTime() != null)
                .mapToLong(this::getSessionDurationInMinutes)
                .average();

        return avgDuration.isPresent() ? roundToTwoDecimals(avgDuration.getAsDouble()) : 0;
    }

    private long getSessionDurationInMinutes(GameSession session) {
        return Duration.between(session.getStartTime(), session.getEndTime()).toMinutes();
    }

    private double roundToTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // Top Players
    public List<Map<String, Object>> getTopPlayers(int limit) {
        return users.stream()
                .sorted((u1, u2) -> Integer.compare(u2.getLevel(), u1.getLevel()))
                .limit(limit)
                .map(this::createPlayerStats)
                .collect(Collectors.toList());
    }

    private Map<String, Object> createPlayerStats(User user) {
        Map<String, Object> playerStats = new HashMap<>();
        playerStats.put("username", user.getUsername());
        playerStats.put("level", user.getLevel());
        playerStats.put("experience", user.getExperience());
        playerStats.put("gamesPlayed", user.getGamesPlayed());
        playerStats.put("victories", countUserVictories(user.getUsername()));
        return playerStats;
    }

    private long countUserVictories(String username) {
        return gameSessions.stream()
                .filter(session -> session.getUser().getUsername().equals(username))
                .filter(GameSession::isVictory)
                .count();
    }

    // Recent gaming sessions
    public List<Map<String, Object>> getRecentSessions(int limit) {
        return gameSessions.stream()
                .filter(GameSession::isCompleted)
                .filter(session -> session.getStartTime() != null && session.getEndTime() != null)
                .sorted((s1, s2) -> s2.getEndTime().compareTo(s1.getEndTime()))
                .limit(limit)
                .map(this::createSessionInfo)
                .collect(Collectors.toList());
    }

    private Map<String, Object> createSessionInfo(GameSession session) {
        Map<String, Object> sessionInfo = new HashMap<>();
        sessionInfo.put("username", session.getUser().getUsername());
        sessionInfo.put("gameType", session.getGameType());
        sessionInfo.put("score", session.getScore());
        sessionInfo.put("victory", session.isVictory());
        sessionInfo.put("duration", getFormattedDuration(session));
        sessionInfo.put("endTime", session.getEndTime());
        return sessionInfo;
    }

    private String getFormattedDuration(GameSession session) {
        if (session.getStartTime() != null && session.getEndTime() != null) {
            Duration duration = Duration.between(session.getStartTime(), session.getEndTime());
            long minutes = duration.toMinutes();
            long seconds = duration.minusMinutes(minutes).getSeconds();
            return String.format("%d мин %d сек", minutes, seconds);
        }
        return "0 мин";
    }

    // Statistics for a specific user
    public Map<String, Object> getUserStats(String username) {
        User user = findUserByUsername(username);

        if (user == null) {
            return Collections.emptyMap();
        }

        List<GameSession> userSessions = getUserSessions(username);
        return createUserStats(user, userSessions, username);
    }

    private User findUserByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    private List<GameSession> getUserSessions(String username) {
        return gameSessions.stream()
                .filter(session -> session.getUser().getUsername().equals(username))
                .collect(Collectors.toList());
    }

    private Map<String, Object> createUserStats(User user, List<GameSession> userSessions, String username) {
        Map<String, Object> stats = new HashMap<>();
        int totalGames = userSessions.size();
        long victories = countVictories(userSessions);
        double winRate = calculateWinRate(totalGames, victories);
        double averageScore = calculateAverageScore(userSessions);

        stats.put("username", username);
        stats.put("level", user.getLevel());
        stats.put("totalGames", totalGames);
        stats.put("victories", victories);
        stats.put("winRate", roundToTwoDecimals(winRate));
        stats.put("averageScore", averageScore);
        stats.put("preferredGame", getPreferredGame(userSessions));

        return stats;
    }

    private long countVictories(List<GameSession> sessions) {
        return sessions.stream().filter(GameSession::isVictory).count();
    }

    private double calculateWinRate(int totalGames, long victories) {
        return totalGames > 0 ? (double) victories / totalGames * 100 : 0;
    }

    private double calculateAverageScore(List<GameSession> sessions) {
        OptionalDouble avgScore = sessions.stream()
                .mapToInt(GameSession::getScore)
                .average();

        return avgScore.isPresent() ? roundToTwoDecimals(avgScore.getAsDouble()) : 0;
    }

    private String getPreferredGame(List<GameSession> sessions) {
        if (sessions.isEmpty()) return "Нет данных";

        Map<String, Long> gameCount = sessions.stream()
                .collect(Collectors.groupingBy(
                        GameSession::getGameType,
                        Collectors.counting()
                ));

        return gameCount.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Неизвестно");
    }

    // Method for getting all users (for testing)
    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    //Method for getting all sessions (for testing)
    public List<GameSession> getGameSessions() {
        return new ArrayList<>(gameSessions);
    }
}