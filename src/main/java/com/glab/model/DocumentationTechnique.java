package com.glab.model;

/**
 * Subclass representing technical documentation in the laboratory.
 */
public class DocumentationTechnique extends Ressource {
    private String auteurConstructeur;
    private int nbPages;
    private String lienPdf;

    /**
     * Constructor for DocumentationTechnique.
     *
     * @param id The unique identifier.
     * @param designation The name/title of the documentation.
     * @param emplacement The location in the lab.
     * @param quantite The available quantity.
     * @param auteurConstructeur The author or manufacturer.
     * @param nbPages Number of pages.
     * @param lienPdf Link to the PDF manual.
     */
    public DocumentationTechnique(int id, String designation, String emplacement, int quantite, 
                                  String auteurConstructeur, int nbPages, String lienPdf) {
        super(id, designation, emplacement, quantite);
        this.auteurConstructeur = auteurConstructeur;
        this.nbPages = nbPages;
        this.lienPdf = lienPdf;
    }

    // Getters and Setters

    public String getAuteurConstructeur() {
        return auteurConstructeur;
    }

    public void setAuteurConstructeur(String auteurConstructeur) {
        this.auteurConstructeur = auteurConstructeur;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }

    public String getLienPdf() {
        return lienPdf;
    }

    public void setLienPdf(String lienPdf) {
        this.lienPdf = lienPdf;
    }

    @Override
    public String getType() {
        return "DOCUMENTATION";
    }

    @Override
    public String diagnostic() {
        return super.diagnostic() + " | Author: " + auteurConstructeur + " | Pages: " + nbPages;
    }
}
