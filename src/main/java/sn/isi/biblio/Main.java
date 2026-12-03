package sn.isi.biblio;


import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Category;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection cnx = DatabaseConnection.getConnection()){
            System.out.println("Connexion reussie");
        } catch (SQLException e) {
            System.out.println("Connexion impossible : " + e.getMessage());
        }
        Category cat = new Category(1, "Roman");
        System.out.println(cat);
        cat.setLabel("Poeme");
        System.out.println(cat);
    }
}