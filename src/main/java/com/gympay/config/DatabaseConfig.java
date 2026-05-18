package com.gympay.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {
    private static DatabaseConfig instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:gympay.db";

    private DatabaseConfig() {
        try {
            Class.forName("org.sqlite.JDBC");
            this.connection = DriverManager.getConnection(DB_URL);
            crearTablas();
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    public static DatabaseConfig getInstance() {
        if (instance == null) {
            instance = new DatabaseConfig();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    private void crearTablas() throws SQLException {
        String sql = 
            "CREATE TABLE IF NOT EXISTS clients (" +
            "    id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "    dni TEXT UNIQUE NOT NULL," +
            "    name TEXT NOT NULL," +
            "    email TEXT," +
            "    phone TEXT," +
            "    address TEXT," +
            "    notes TEXT," +
            "    photo_url TEXT," +
            "    status TEXT DEFAULT 'active'," +
            "    created_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
            ");" +
            "CREATE TABLE IF NOT EXISTS plans (" +
            "    id INTEGER PRIMARY KEY AUTOINCREMENT," +
            "    name TEXT NOT NULL," +
            "    price REAL NOT NULL," +
            "    duration_days INTEGER NOT NULL," +
            "    description TEXT," +
            "    created_at DATETIME DEFAULT CURRENT_TIMESTAMP" +
            ");";
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }
}