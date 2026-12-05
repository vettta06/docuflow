package docuflow.config;

import java.sql.Connection;
import java.sql.DatabaseMetaData;

public class DatabaseConnectionTest {

    public static void main(String[] args) {
        try (Connection connection = DatabaseConnection.getConnection()) {

            DatabaseMetaData metaData = connection.getMetaData();

            System.out.println("Подключение к PostgreSQL успешно!");
            System.out.println("База данных: " + metaData.getDatabaseProductName());
            System.out.println("Версия: " + metaData.getDatabaseProductVersion());
            System.out.println("URL: " + metaData.getURL());

        } catch (Exception e) {
            System.out.println("Ошибка подключения к БД:");
            e.printStackTrace();
        }
    }
}
