package com.codecool.dungeoncrawl.logic;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class GameDatabaseManager {

    private static final String DB_URL = "jdbc:h2:./game_db";
    private static final int SAVE_VERSION = 1;
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    public void createTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS game_state_v2 ("
                + "id INTEGER PRIMARY KEY, "
                + "save_version INTEGER NOT NULL, "
                + "game_state TEXT NOT NULL)";

        try (Connection connection = DriverManager.getConnection(DB_URL);
             Statement statement = connection.createStatement()) {
            statement.execute(sql);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not initialize save database.", e);
        }
    }

    public void save(GameState state) {
        String sql = "MERGE INTO game_state_v2 (id, save_version, game_state) VALUES (1, ?, ?)";

        try {
            String json = OBJECT_MAPPER.writeValueAsString(
                    new StoredGameState(SAVE_VERSION, state));

            try (Connection connection = DriverManager.getConnection(DB_URL);
                 PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, SAVE_VERSION);
                statement.setString(2, json);
                statement.executeUpdate();
            }
        } catch (JsonProcessingException | SQLException e) {
            throw new IllegalStateException("Could not save game.", e);
        }
    }

    public GameState load() {
        String sql = "SELECT save_version, game_state FROM game_state_v2 WHERE id = 1";

        try (Connection connection = DriverManager.getConnection(DB_URL);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            if (!resultSet.next()) {
                return null;
            }

            int version = resultSet.getInt("save_version");
            if (version != SAVE_VERSION) {
                throw new IllegalStateException("Unsupported save version: " + version);
            }

            StoredGameState stored = OBJECT_MAPPER.readValue(
                    resultSet.getString("game_state"), StoredGameState.class);
            return stored.gameState();
        } catch (Exception e) {
            throw new IllegalStateException("Could not load game.", e);
        }
    }
}
