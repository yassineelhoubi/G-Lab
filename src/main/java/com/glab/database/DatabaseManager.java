package com.glab.database;

import com.glab.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class to manage database connections and operations using JDBC SQLite.
 */
public class DatabaseManager {
    // Connection URL: Database will be stored in a file named "glab_parc.db"
    private static final String URL = "jdbc:sqlite:glab_parc.db";

    /**
     * Establishes and returns a connection to the SQLite database.
     *
     * @return Connection object.
     * @throws SQLException If a database access error occurs.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /**
     * Initializes the database by creating the unified 'ressources' table if it does not exist.
     * Uses the Single Table strategy for inheritance mapping.
     */
    public static void initialiserBase() {
        String sql = "CREATE TABLE IF NOT EXISTS ressources ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "type TEXT NOT NULL,"
                + "designation TEXT NOT NULL,"
                + "emplacement TEXT NOT NULL,"
                + "quantite INTEGER NOT NULL,"
                + "marque TEXT,"
                + "nb_entrees_sorties INTEGER,"
                + "protocole_reseau TEXT,"
                + "masse REAL,"
                + "autonomie_vol INTEGER,"
                + "type_capteur TEXT,"
                + "auteur_constructeur TEXT,"
                + "nb_pages INTEGER,"
                + "lien_pdf TEXT"
                + ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Base de données initialisée avec succès.");
        } catch (SQLException e) {
            System.err.println("Erreur d'initialisation de la base : " + e.getMessage());
        }
    }

    /**
     * Inserts an EquipementAutomate into the database using PreparedStatement to prevent SQL injection.
     */
    public static void ajouterAutomate(EquipementAutomate automate) throws SQLException {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, marque, nb_entrees_sorties, protocole_reseau) "
                   + "VALUES('AUTOMATE', ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, automate.getDesignation());
            pstmt.setString(2, automate.getEmplacement());
            pstmt.setInt(3, automate.getQuantite());
            pstmt.setString(4, automate.getMarque());
            pstmt.setInt(5, automate.getNbEntreesSorties());
            pstmt.setString(6, automate.getProtocoleReseau());
            pstmt.executeUpdate();
        }
    }

    /**
     * Inserts an EquipementDrone into the database.
     */
    public static void ajouterDrone(EquipementDrone drone) throws SQLException {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, masse, autonomie_vol, type_capteur) "
                   + "VALUES('DRONE', ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, drone.getDesignation());
            pstmt.setString(2, drone.getEmplacement());
            pstmt.setInt(3, drone.getQuantite());
            pstmt.setDouble(4, drone.getMasse());
            pstmt.setInt(5, drone.getAutonomieVol());
            pstmt.setString(6, drone.getTypeCapteur());
            pstmt.executeUpdate();
        }
    }

    /**
     * Inserts a DocumentationTechnique into the database.
     */
    public static void ajouterDocumentation(DocumentationTechnique doc) throws SQLException {
        String sql = "INSERT INTO ressources(type, designation, emplacement, quantite, auteur_constructeur, nb_pages, lien_pdf) "
                   + "VALUES('DOCUMENTATION', ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, doc.getDesignation());
            pstmt.setString(2, doc.getEmplacement());
            pstmt.setInt(3, doc.getQuantite());
            pstmt.setString(4, doc.getAuteurConstructeur());
            pstmt.setInt(5, doc.getNbPages());
            pstmt.setString(6, doc.getLienPdf());
            pstmt.executeUpdate();
        }
    }

    /**
     * Reads all records from the database and reconstructs the appropriate polymorphic objects.
     *
     * @return A list of all Ressource objects.
     */
    public static List<Ressource> chargerToutesLesRessources() {
        List<Ressource> liste = new ArrayList<>();
        String sql = "SELECT * FROM ressources";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String type = rs.getString("type");
                String designation = rs.getString("designation");
                String emplacement = rs.getString("emplacement");
                int quantite = rs.getInt("quantite");

                if ("DRONE".equals(type)) {
                    double masse = rs.getDouble("masse");
                    int autonomieVol = rs.getInt("autonomie_vol");
                    String typeCapteur = rs.getString("type_capteur");
                    liste.add(new EquipementDrone(id, designation, emplacement, quantite, masse, autonomieVol, typeCapteur));
                } else if ("AUTOMATE".equals(type)) {
                    String marque = rs.getString("marque");
                    int nbIos = rs.getInt("nb_entrees_sorties");
                    String protocole = rs.getString("protocole_reseau");
                    liste.add(new EquipementAutomate(id, designation, emplacement, quantite, marque, nbIos, protocole));
                } else if ("DOCUMENTATION".equals(type)) {
                    String auteur = rs.getString("auteur_constructeur");
                    int nbPages = rs.getInt("nb_pages");
                    String lienPdf = rs.getString("lien_pdf");
                    liste.add(new DocumentationTechnique(id, designation, emplacement, quantite, auteur, nbPages, lienPdf));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur de chargement : " + e.getMessage());
        }
        return liste;
    }
}
