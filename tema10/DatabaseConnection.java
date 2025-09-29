package tema10;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // Константи за URL, потребителско име и парола на базата данни
    private static final String URL = "jdbc:mysql://localhost:3306/your_database";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "192837465M@";
    private static Connection connection;

    // Частен конструктор, за да не се създават нови инстанции на класа
    private DatabaseConnection() {}

    // Метод за връщане на единствената връзка към базата данни
    public static Connection getConnection() {
        try {
            // Ако връзката не е съществуваща или е затворена, създаваме нова
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (SQLException e) {
            // Извеждаме съобщение за грешка при създаване на връзката
            System.err.println("Database connection error: " + e.getMessage());
        }
        return connection;  // Връща активната връзка към базата данни
    }
}
