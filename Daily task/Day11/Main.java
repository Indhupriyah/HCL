import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/campus_marketplace";
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        String sql = "SELECT item_name, price FROM products";

        if (user == null || password == null) {
            System.out.println("Set DB_USER and DB_PASSWORD before running.");
            return;
        }

        try (Connection connection =
                     DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                System.out.println(result.getString("item_name")
                        + " - Rs. " + result.getBigDecimal("price"));
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}

/*
Before running:
1. Create database campus_marketplace.
2. Create products(item_name VARCHAR(100), price DECIMAL(10,2)).
3. Add MySQL Connector/J to the project classpath.
4. Set DB_USER and DB_PASSWORD environment variables.
*/
