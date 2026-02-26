package cabinetMedical.conf;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;

public class DatabaseConnection {

    private static Properties props;
    private static final String CONFIG_FILE = "cabinetMedical/conf/database.properties";

    static {
        try {
            // Charger le fichier de configuration
            props = new Properties();
            try (InputStream input = DatabaseConnection.class
                    .getClassLoader()
                    .getResourceAsStream(CONFIG_FILE)) {
                props.load(input);
            } catch (IOException e) {
                // Utiliser les valeurs par défaut si le fichier n'est pas trouvé
                System.err.println("Fichier de configuration cabinetMedical non trouvé, utilisation des valeurs par défaut");
                setDefaultProperties();
            }
        } catch (Exception e) {
            System.err.println("Erreur lors du chargement de la configuration cabinetMedical: " + e.getMessage());
            setDefaultProperties();
        }
    }

    private static void setDefaultProperties() {
        props.setProperty("db.url", "jdbc:mysql://localhost:3306/rendmedical");
        props.setProperty("db.username", "root");
        props.setProperty("db.password", "");
        props.setProperty("db.driver", "com.mysql.cj.jdbc.Driver");
    }

    public static Connection getConnection() throws SQLException {
        Connection connection = null;
        
        try {
            // Charger le driver MySQL
            Class.forName(props.getProperty("db.driver"));
            
            // Obtenir les propriétés de connexion
            String url = props.getProperty("db.url");
            String username = props.getProperty("db.username");
            String password = props.getProperty("db.password");
            
            connection = DriverManager.getConnection(url, username, password);
            
            if (connection != null) {
                System.out.println("CabinetMedical: Connexion à la base de données établie avec succès");
            } else {
                System.err.println("CabinetMedical: Échec de la connexion à la base de données");
            }
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("CabinetMedical: Erreur lors de la connexion: " + e.getMessage());
            throw new SQLException("CabinetMedical: Impossible d'obtenir une connexion à la base de données", e);
        }
        
        return connection;
    }

    public static Properties getProperties() {
        return props;
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("CabinetMedical: Connexion fermée avec succès");
            } catch (SQLException e) {
                System.err.println("CabinetMedical: Erreur lors de la fermeture de la connexion: " + e.getMessage());
            }
        }
    }
}
