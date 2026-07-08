package com.glab.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;

/**
 * The main graphical user interface for the G-Lab application.
 * Contains purely visual components.
 */
public class MainView extends JFrame {

    private JTable tableRessources;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    // Form inputs - Common
    private JComboBox<String> typeComboBox;
    private JTextField txtDesignation;
    private JTextField txtEmplacement;
    private JTextField txtQuantite;

    // Form inputs - Automate
    private JTextField txtMarque;
    private JTextField txtNbIos;
    private JTextField txtProtocole;

    // Form inputs - Drone
    private JTextField txtMasse;
    private JTextField txtAutonomie;
    private JTextField txtCapteur;

    // Form inputs - Documentation
    private JTextField txtAuteur;
    private JTextField txtNbPages;
    private JTextField txtLienPdf;

    private JButton btnAjouter;

    public MainView() {
        setTitle("G-Lab - Gestion des Ressources");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Top Panel: Search
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Recherche Rapide: "));
        searchField = new JTextField(30);
        topPanel.add(searchField);
        add(topPanel, BorderLayout.NORTH);

        // Center Panel: Table
        String[] columns = {"ID", "Type", "Désignation", "Emplacement", "Quantité", "Détails"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Table read-only
            }
        };
        tableRessources = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableRessources);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom/Right Panel: Adaptive Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Ajouter une ressource"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;
        
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1;
        typeComboBox = new JComboBox<>(new String[]{"AUTOMATE", "DRONE", "DOCUMENTATION"});
        formPanel.add(typeComboBox, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Désignation:"), gbc);
        gbc.gridx = 1;
        txtDesignation = new JTextField(15);
        formPanel.add(txtDesignation, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Emplacement:"), gbc);
        gbc.gridx = 1;
        txtEmplacement = new JTextField(15);
        formPanel.add(txtEmplacement, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Quantité:"), gbc);
        gbc.gridx = 1;
        txtQuantite = new JTextField(15);
        formPanel.add(txtQuantite, gbc);

        // Automate fields
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Marque:"), gbc);
        gbc.gridx = 1;
        txtMarque = new JTextField(15);
        formPanel.add(txtMarque, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Nb Entrées/Sorties:"), gbc);
        gbc.gridx = 1;
        txtNbIos = new JTextField(15);
        formPanel.add(txtNbIos, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Protocole Réseau:"), gbc);
        gbc.gridx = 1;
        txtProtocole = new JTextField(15);
        formPanel.add(txtProtocole, gbc);

        // Drone fields
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Masse (kg):"), gbc);
        gbc.gridx = 1;
        txtMasse = new JTextField(15);
        formPanel.add(txtMasse, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Autonomie (min):"), gbc);
        gbc.gridx = 1;
        txtAutonomie = new JTextField(15);
        formPanel.add(txtAutonomie, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Capteur Embarqué:"), gbc);
        gbc.gridx = 1;
        txtCapteur = new JTextField(15);
        formPanel.add(txtCapteur, gbc);

        // Documentation fields
        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Auteur/Constructeur:"), gbc);
        gbc.gridx = 1;
        txtAuteur = new JTextField(15);
        formPanel.add(txtAuteur, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Nb Pages:"), gbc);
        gbc.gridx = 1;
        txtNbPages = new JTextField(15);
        formPanel.add(txtNbPages, gbc);

        row++;
        gbc.gridx = 0; gbc.gridy = row;
        formPanel.add(new JLabel("Lien PDF:"), gbc);
        gbc.gridx = 1;
        txtLienPdf = new JTextField(15);
        formPanel.add(txtLienPdf, gbc);

        row++;
        gbc.gridx = 1; gbc.gridy = row;
        btnAjouter = new JButton("Ajouter Ressource");
        formPanel.add(btnAjouter, gbc);

        add(formPanel, BorderLayout.EAST);
        
        updateFormVisibility(); // Initialize visibility
    }

    /**
     * Enables or disables form fields based on the selected resource type.
     */
    public void updateFormVisibility() {
        String type = (String) typeComboBox.getSelectedItem();

        boolean isAutomate = "AUTOMATE".equals(type);
        txtMarque.setEnabled(isAutomate);
        txtNbIos.setEnabled(isAutomate);
        txtProtocole.setEnabled(isAutomate);

        boolean isDrone = "DRONE".equals(type);
        txtMasse.setEnabled(isDrone);
        txtAutonomie.setEnabled(isDrone);
        txtCapteur.setEnabled(isDrone);

        boolean isDoc = "DOCUMENTATION".equals(type);
        txtAuteur.setEnabled(isDoc);
        txtNbPages.setEnabled(isDoc);
        txtLienPdf.setEnabled(isDoc);
    }

    // Getters for Controller to access components
    public JTable getTableRessources() { return tableRessources; }
    public DefaultTableModel getTableModel() { return tableModel; }
    public JTextField getSearchField() { return searchField; }
    public JComboBox<String> getTypeComboBox() { return typeComboBox; }
    public JButton getBtnAjouter() { return btnAjouter; }

    public String getDesignation() { return txtDesignation.getText(); }
    public String getEmplacement() { return txtEmplacement.getText(); }
    public String getQuantite() { return txtQuantite.getText(); }
    public String getMarque() { return txtMarque.getText(); }
    public String getNbIos() { return txtNbIos.getText(); }
    public String getProtocole() { return txtProtocole.getText(); }
    public String getMasse() { return txtMasse.getText(); }
    public String getAutonomie() { return txtAutonomie.getText(); }
    public String getCapteur() { return txtCapteur.getText(); }
    public String getAuteur() { return txtAuteur.getText(); }
    public String getNbPages() { return txtNbPages.getText(); }
    public String getLienPdf() { return txtLienPdf.getText(); }

    /**
     * Displays an error message using JOptionPane.
     */
    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur de saisie", JOptionPane.ERROR_MESSAGE);
    }

    /**
     * Displays a success message using JOptionPane.
     */
    public void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Succès", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Clears the input fields after successful insertion.
     */
    public void clearForm() {
        txtDesignation.setText("");
        txtEmplacement.setText("");
        txtQuantite.setText("");
        txtMarque.setText("");
        txtNbIos.setText("");
        txtProtocole.setText("");
        txtMasse.setText("");
        txtAutonomie.setText("");
        txtCapteur.setText("");
        txtAuteur.setText("");
        txtNbPages.setText("");
        txtLienPdf.setText("");
    }
}
