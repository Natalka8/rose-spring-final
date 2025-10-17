
-- -- Creation of tables
CREATE TABLE IF NOT EXISTS users (
                                     id SERIAL PRIMARY KEY,
                                     username VARCHAR(100) UNIQUE NOT NULL,
                                     password VARCHAR(255) NOT NULL,
                                     email VARCHAR(255),
                                     created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                     last_login TIMESTAMP NULL,
                                     is_active BOOLEAN DEFAULT TRUE
);

-- Game save table
CREATE TABLE IF NOT EXISTS game_saves (
                                          id SERIAL PRIMARY KEY,
                                          username VARCHAR(100) NOT NULL,
                                          current_location VARCHAR(100) NOT NULL DEFAULT 'start',
                                          inventory_lantern BOOLEAN DEFAULT FALSE,
                                          inventory_scroll BOOLEAN DEFAULT FALSE,
                                          inventory_amulet BOOLEAN DEFAULT FALSE,
                                          score INT DEFAULT 0,
                                          saved_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                          UNIQUE (username)
);

-- Game statistics table
CREATE TABLE IF NOT EXISTS game_stats (
                                          id SERIAL PRIMARY KEY,
                                          username VARCHAR(100) NOT NULL,
                                          completed BOOLEAN DEFAULT FALSE,
                                          completion_time INT DEFAULT 0,
                                          completed_at TIMESTAMP NULL,
                                          score INT DEFAULT 0
);

-- Player achievements table
CREATE TABLE IF NOT EXISTS player_achievements (
                                                   id SERIAL PRIMARY KEY,
                                                   username VARCHAR(100) NOT NULL,
                                                   achievement_name VARCHAR(100) NOT NULL,
                                                   achievement_description TEXT,
                                                   unlocked_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert test data (using ON CONFLICT for PostgreSQL instead of INSERT IGNORE)
INSERT INTO users (username, password, email) VALUES
                                                  ('admin', 'admin', 'admin@example.com'),
                                                  ('test_user', 'password', 'test@example.com')
ON CONFLICT (username) DO NOTHING;

INSERT INTO game_saves (username, current_location, score) VALUES
                                                               ('admin', 'forest', 100),
                                                               ('test_user', 'cave', 50)
ON CONFLICT (username) DO NOTHING;

INSERT INTO game_stats (username, completed, completion_time, score) VALUES
                                                                         ('admin', TRUE, 1800, 300),
                                                                         ('test_user', FALSE, 900, 150);

INSERT INTO player_achievements (username, achievement_name, achievement_description) VALUES
                                                                                          ('admin', 'Первопроходец', 'Завершил квест впервые'),
                                                                                          ('test_user', 'Исследователь', 'Открыл 5 локаций');

-- Creating indexes
CREATE INDEX IF NOT EXISTS idx_users_username ON users(username);
CREATE INDEX IF NOT EXISTS idx_game_saves_username ON game_saves(username);
CREATE INDEX IF NOT EXISTS idx_game_stats_username ON game_stats(username);
CREATE INDEX IF NOT EXISTS idx_player_achievements_username ON player_achievements(username);