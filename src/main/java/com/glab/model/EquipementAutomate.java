package com.glab.model;

/**
 * Subclass representing an automated equipment (Automate) in the laboratory.
 */
public class EquipementAutomate extends Ressource {
    private String marque;
    private int nbEntreesSorties;
    private String protocoleReseau;

    /**
     * Constructor for EquipementAutomate.
     *
     * @param id The unique identifier.
     * @param designation The name of the equipment.
     * @param emplacement The location in the lab.
     * @param quantite The available quantity.
     * @param marque The brand of the equipment.
     * @param nbEntreesSorties Number of Inputs/Outputs.
     * @param protocoleReseau The network protocol used (e.g., Modbus, Profinet).
     */
    public EquipementAutomate(int id, String designation, String emplacement, int quantite, 
                              String marque, int nbEntreesSorties, String protocoleReseau) {
        super(id, designation, emplacement, quantite);
        this.marque = marque;
        this.nbEntreesSorties = nbEntreesSorties;
        this.protocoleReseau = protocoleReseau;
    }

    // Getters and Setters

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public int getNbEntreesSorties() {
        return nbEntreesSorties;
    }

    public void setNbEntreesSorties(int nbEntreesSorties) {
        this.nbEntreesSorties = nbEntreesSorties;
    }

    public String getProtocoleReseau() {
        return protocoleReseau;
    }

    public void setProtocoleReseau(String protocoleReseau) {
        this.protocoleReseau = protocoleReseau;
    }

    @Override
    public String getType() {
        return "AUTOMATE";
    }

    @Override
    public String diagnostic() {
        return super.diagnostic() + " | Protocol: " + protocoleReseau + " | I/O: " + nbEntreesSorties;
    }
}
