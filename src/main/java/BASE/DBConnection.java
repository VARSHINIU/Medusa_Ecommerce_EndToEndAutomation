package BASE;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/medusa-my-medusa-store",
                    "medusa_admin",
                    "1234"
            );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
