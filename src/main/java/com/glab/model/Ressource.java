package com.glab.model;

/**
 * Abstract class representing a generic resource in the laboratory.
 * It serves as the base for all specific types of equipment and documents.
 */
public abstract class Ressource {
    protected int id;
    protected String designation;
    protected String emplacement;
    protected int quantite;

    /**
     * Default constructor.
     */
    public Ressource() {
    }

    /**
     * Constructor with parameters.
     *
     * @param id The unique identifier (usually auto-incremented by DB).
     * @param designation The name or title of the resource.
     * @param emplacement The physical location in the lab.
     * @param quantite The available quantity.
     */
    public Ressource(int id, String designation, String emplacement, int quantite) {
        this.id = id;
        this.designation = designation;
        this.emplacement = emplacement;
        this.quantite = quantite;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getEmplacement() {
        return emplacement;
    }

    public void setEmplacement(String emplacement) {
        this.emplacement = emplacement;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    /**
     * Abstract method to get the specific type of the resource.
     * Must be implemented by subclasses.
     *
     * @return A string representing the resource type.
     */
    public abstract String getType();

    /**
     * Diagnostic/state method providing an overview of the resource's current status.
     *
     * @return A string detailing the resource's status.
     */
    public String diagnostic() {
        if (quantite > 0) {
            return "Status: Available (" + quantite + " unit(s) in " + emplacement + ")";
        } else {
            return "Status: Out of Stock";
        }
    }
}
