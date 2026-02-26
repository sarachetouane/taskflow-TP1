package ma.cabinetDentaire.conf;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DatabaseConnection {

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {

        try {
            Properties props = new Properties();
            InputStream input = DatabaseConnection.class
                    .getClassLoader()
                    .getResourceAsStream("config/db.properties");

            if (input == null) {
                throw new RuntimeException("Fichier db.properties introuvable !");
            }

            props.load(input);

            String url = props.getProperty("jdbc.url");
            String user = props.getProperty("jdbc.username");
            String password = props.getProperty("jdbc.password");
            String driver = props.getProperty("jdbc.driver");

            Class.forName(driver);

            return DriverManager.getConnection(url, user, password);

        } catch (Exception e) {
            throw new SQLException("Erreur connexion BD", e);
        }
    }
}
