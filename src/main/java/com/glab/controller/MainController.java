package com.glab.controller;

import com.glab.database.DatabaseManager;
import com.glab.model.*;
import com.glab.view.MainView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 * Controller class connecting the MainView, DatabaseManager, and the POO models.
 * Applies the MVC architecture strictly.
 */
public class MainController {

    private MainView view;

    public MainController(MainView view) {
        this.view = view;
        initController();
        loadDataToTable();
    }

    private void initController() {
        // Event listener for combo box to adapt the form
        view.getTypeComboBox().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.updateFormVisibility();
            }
        });

        // Event listener for the "Ajouter" button
        view.getBtnAjouter().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ajouterRessource();
            }
        });

        // Event listener for search filtering
        view.getSearchField().addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = view.getSearchField().getText();
                DefaultTableModel model = view.getTableModel();
                TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
                view.getTableRessources().setRowSorter(sorter);
                if (text.trim().length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    // Filter globally (case insensitive)
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                }
            }
        });
    }

    /**
     * Loads the resources from the database and updates the JTable model.
     */
    private void loadDataToTable() {
        DefaultTableModel model = view.getTableModel();
        model.setRowCount(0); // Clear table

        List<Ressource> ressources = DatabaseManager.chargerToutesLesRessources();
        for (Ressource r : ressources) {
            String details = "";
            if (r instanceof EquipementAutomate) {
                EquipementAutomate a = (EquipementAutomate) r;
                details = "Marque: " + a.getMarque() + ", I/O: " + a.getNbEntreesSorties() + ", Protocole: " + a.getProtocoleReseau();
            } else if (r instanceof EquipementDrone) {
                EquipementDrone d = (EquipementDrone) r;
                details = "Masse: " + d.getMasse() + "kg, Autonomie: " + d.getAutonomieVol() + "min, Capteur: " + d.getTypeCapteur();
            } else if (r instanceof DocumentationTechnique) {
                DocumentationTechnique d = (DocumentationTechnique) r;
                details = "Auteur: " + d.getAuteurConstructeur() + ", Pages: " + d.getNbPages() + ", PDF: " + d.getLienPdf();
            }

            model.addRow(new Object[]{
                    r.getId(),
                    r.getType(),
                    r.getDesignation(),
                    r.getEmplacement(),
                    r.getQuantite(),
                    details
            });
        }
    }

    /**
     * Handles adding a resource by validating inputs and saving to the DB.
     */
    private void ajouterRessource() {
        try {
            String type = (String) view.getTypeComboBox().getSelectedItem();
            String designation = view.getDesignation();
            String emplacement = view.getEmplacement();
            String quantiteStr = view.getQuantite();

            if (designation.isEmpty() || emplacement.isEmpty() || quantiteStr.isEmpty()) {
                view.showError("Les champs Désignation, Emplacement et Quantité sont obligatoires.");
                return;
            }

            int quantite = Integer.parseInt(quantiteStr);
            if (quantite < 0) {
                view.showError("La quantité ne peut pas être négative.");
                return;
            }

            if ("AUTOMATE".equals(type)) {
                String marque = view.getMarque();
                String nbIosStr = view.getNbIos();
                String protocole = view.getProtocole();

                if (marque.isEmpty() || nbIosStr.isEmpty() || protocole.isEmpty()) {
                    view.showError("Veuillez remplir tous les champs spécifiques à l'automate.");
                    return;
                }

                int nbIos = Integer.parseInt(nbIosStr);
                EquipementAutomate automate = new EquipementAutomate(0, designation, emplacement, quantite, marque, nbIos, protocole);
                DatabaseManager.ajouterAutomate(automate);

            } else if ("DRONE".equals(type)) {
                String masseStr = view.getMasse();
                String autonomieStr = view.getAutonomie();
                String capteur = view.getCapteur();

                if (masseStr.isEmpty() || autonomieStr.isEmpty() || capteur.isEmpty()) {
                    view.showError("Veuillez remplir tous les champs spécifiques au drone.");
                    return;
                }

                double masse = Double.parseDouble(masseStr);
                int autonomie = Integer.parseInt(autonomieStr);
                if (masse < 0 || autonomie < 0) {
                    view.showError("Masse et Autonomie doivent être positives.");
                    return;
                }

                EquipementDrone drone = new EquipementDrone(0, designation, emplacement, quantite, masse, autonomie, capteur);
                DatabaseManager.ajouterDrone(drone);

            } else if ("DOCUMENTATION".equals(type)) {
                String auteur = view.getAuteur();
                String nbPagesStr = view.getNbPages();
                String lien = view.getLienPdf();

                if (auteur.isEmpty() || nbPagesStr.isEmpty() || lien.isEmpty()) {
                    view.showError("Veuillez remplir tous les champs spécifiques à la documentation.");
                    return;
                }

                int nbPages = Integer.parseInt(nbPagesStr);
                if (nbPages <= 0) {
                    view.showError("Le nombre de pages doit être positif.");
                    return;
                }

                DocumentationTechnique doc = new DocumentationTechnique(0, designation, emplacement, quantite, auteur, nbPages, lien);
                DatabaseManager.ajouterDocumentation(doc);
            }

            view.showSuccess("Ressource ajoutée avec succès !");
            view.clearForm();
            loadDataToTable(); // Refresh table

        } catch (NumberFormatException ex) {
            view.showError("Format numérique invalide. Veuillez vérifier vos saisies (quantité, nombres).");
        } catch (Exception ex) {
            view.showError("Erreur inattendue : " + ex.getMessage());
        }
    }
}
