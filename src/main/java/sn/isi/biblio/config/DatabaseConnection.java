package sn.isi.biblio.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseConnection {
    private static final Properties PROPS = new Properties();

    // DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties") permet d'aller chercher db.properties dans ressources et l'ouvre en lecture.
    // InputStream est un tuyau qui permet de lire le fichier
     static{
        try (
                InputStream in = DatabaseConnection.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) throw new IllegalStateException("db.properties introuvable");

            PROPS.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Erreur de la lecture de db.properties", e);
        }

    }
    public static Connection getConnection() throws SQLException{
         return DriverManager.getConnection(PROPS.getProperty("db.url"), PROPS.getProperty("db.user"),PROPS.getProperty("db.password"));
    }
}