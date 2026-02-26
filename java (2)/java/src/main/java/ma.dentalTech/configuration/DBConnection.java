package ma.dentalTech.configuration;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/rendmedical?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASS= "root@123";
    private static Connection connection;

    private DBConnection() {}

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASS);
            }
        } catch (Exception e) {
            throw new RuntimeException("❌ Erreur connexion DB", e);
        }
        return connection;
    }
}
