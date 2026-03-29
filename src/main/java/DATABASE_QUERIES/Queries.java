package DATABASE_QUERIES;

import BASE.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class Queries extends DBConnection{

    public static boolean isUserExists(String email) {
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM customer WHERE email='" + email + "'"
            );

            return rs.next();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean GetProductsItem(String productname) {
        try {
            Connection con = DBConnection.getConnection();
            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM product WHERE title='" + productname + "'"
            );

            return rs.next();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
