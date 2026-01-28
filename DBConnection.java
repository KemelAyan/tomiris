import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/oop_db",
                    "postgres",
                    "123"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

