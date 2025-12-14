package org.example;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {
    private static final String PROPERTIES_FILE = "db.properties";
    private static Properties properties;

    static {
        properties = new Properties();
        try (InputStream input = DBConnection.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                System.err.println("Помилка: Файл " + PROPERTIES_FILE + " не знайдено.");
                throw new RuntimeException("Неможливо знайти файл конфігурації БД.");
            }
            properties.load(input);
            Class.forName(properties.getProperty("db.driver"));
        } catch (Exception e) {
            System.err.println("Помилка при ініціалізації підключення до БД: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Не вдалося ініціалізувати підключення до бази даних.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                properties.getProperty("db.url"),
                properties.getProperty("db.username"),
                properties.getProperty("db.password")
        );
    }
}