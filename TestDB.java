import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestDB {
    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jwt", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM users");
            while (rs.next()) {
                System.out.println("User: " + rs.getString("username") + ", Pass: " + rs.getString("password"));
            }
            rs = stmt.executeQuery("SELECT * FROM user_roles");
            while (rs.next()) {
                System.out.println("User ID: " + rs.getString("user_id") + ", Role ID: " + rs.getString("role_id"));
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
