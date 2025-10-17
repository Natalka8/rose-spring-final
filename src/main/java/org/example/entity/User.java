package org.example.entity;

import java.time.LocalDateTime;

public class User {
    private Long id;
    private String username;
    private String email;
    private String password;
    private int level;
    private int health;
    private int maxHealth;
    private int gold;
    private int experience;
    private int maxExperience;
    private int gamesPlayed;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;

    // Constructors
    public User() {
        this.level = 1;
        this.health = 100;
        this.maxHealth = 100;
        this.gold = 0;
        this.experience = 0;
        this.maxExperience = 100;
        this.gamesPlayed = 0;
        this.createdAt = LocalDateTime.now();
    }
    // Constructor with username, email, and password
    public User(String username, String email, String password) {
        this();
        this.username = username;
        this.email = email;
        this.password = password;
    }
    public User(String username) {
        this();
        this.username = username;
    }

    // Gaming methods
    public int getMaxHealth() {
        return maxHealth;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public int getMaxExperience() {
        return maxExperience;
    }

    public void setMaxExperience(int maxExperience) {
        this.maxExperience = maxExperience;
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    public void heal(int healAmount) {
        this.health = Math.min(this.maxHealth, this.health + healAmount);
    }

    public void addExperience(int exp) {
        this.experience += exp;
        checkLevelUp();
    }

    public void addGold(int amount) {
        this.gold += amount;
    }

    public boolean spendGold(int amount) {
        if (this.gold >= amount) {
            this.gold -= amount;
            return true;
        }
        return false;
    }

    private void checkLevelUp() {
        while (this.experience >= this.maxExperience) {
            this.experience -= this.maxExperience;
            this.level++;
            this.maxHealth += 20;
            this.health = this.maxHealth; // Полное лечение при повышении уровня
            this.maxExperience = (int)(this.maxExperience * 1.5); // Увеличиваем требуемый опыт
        }
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    // Standard getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email != null ? email : "Не указан"; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password != null ? password : ""; }
    public void setPassword(String password) { this.password = password; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getHealth() { return health; }
    public void setHealth(int health) { this.health = Math.min(health, this.maxHealth); }

    public int getGold() { return gold; }
    public void setGold(int gold) { this.gold = gold; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public int getGamesPlayed() { return gamesPlayed; }
    public void setGamesPlayed(int gamesPlayed) { this.gamesPlayed = gamesPlayed; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getLastLogin() { return lastLogin; }
    public void setLastLogin(LocalDateTime lastLogin) { this.lastLogin = lastLogin; }

    public void incrementGamesPlayed() {
        gamesPlayed++;
    }

    public void updateLastLogin() {
        this.lastLogin = LocalDateTime.now();
    }
}