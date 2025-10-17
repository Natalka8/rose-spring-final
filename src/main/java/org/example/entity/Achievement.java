package org.example.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "achievements")
public class Achievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "achievement_type", length = 50)
    private AchievementType type;

    @Column(name = "points")
    private Integer points = 0;

    @Column(name = "icon", length = 50)
    private String icon = "🏆";

    @Column(name = "achieved_at")
    private LocalDateTime achievedAt;

    @Column(name = "is_hidden")
    private Boolean hidden = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Constructors
    public Achievement() {}

    public Achievement(String name, String description, AchievementType type,
                       Integer points, String icon, User user) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.points = points;
        this.icon = icon;
        this.user = user;
        this.achievedAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public AchievementType getType() { return type; }
    public void setType(AchievementType type) { this.type = type; }

    public Integer getPoints() { return points; }
    public void setPoints(Integer points) { this.points = points; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public LocalDateTime getAchievedAt() { return achievedAt; }
    public void setAchievedAt(LocalDateTime achievedAt) { this.achievedAt = achievedAt; }

    public Boolean getHidden() { return hidden; }
    public void setHidden(Boolean hidden) { this.hidden = hidden; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    // Enum for achievement types
    public enum AchievementType {
        GAMEPLAY, EXPLORATION, COMBAT, COLLECTION, SOCIAL, SPECIAL
    }
}