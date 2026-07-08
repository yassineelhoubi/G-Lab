package com.glab.model;

/**
 * Subclass representing a drone equipment in the laboratory.
 */
public class EquipementDrone extends Ressource {
    private double masse;
    private int autonomieVol; // in minutes
    private String typeCapteur;

    /**
     * Constructor for EquipementDrone.
     *
     * @param id The unique identifier.
     * @param designation The name of the drone.
     * @param emplacement The location in the lab.
     * @param quantite The available quantity.
     * @param masse The mass of the drone (in kg or g).
     * @param autonomieVol Flight time autonomy (in minutes).
     * @param typeCapteur Type of onboard sensor (e.g., RGB Camera, LiDAR).
     */
    public EquipementDrone(int id, String designation, String emplacement, int quantite, 
                           double masse, int autonomieVol, String typeCapteur) {
        super(id, designation, emplacement, quantite);
        this.masse = masse;
        this.autonomieVol = autonomieVol;
        this.typeCapteur = typeCapteur;
    }

    // Getters and Setters

    public double getMasse() {
        return masse;
    }

    public void setMasse(double masse) {
        this.masse = masse;
    }

    public int getAutonomieVol() {
        return autonomieVol;
    }

    public void setAutonomieVol(int autonomieVol) {
        this.autonomieVol = autonomieVol;
    }

    public String getTypeCapteur() {
        return typeCapteur;
    }

    public void setTypeCapteur(String typeCapteur) {
        this.typeCapteur = typeCapteur;
    }

    @Override
    public String getType() {
        return "DRONE";
    }

    @Override
    public String diagnostic() {
        return super.diagnostic() + " | Sensor: " + typeCapteur + " | Flight Time: " + autonomieVol + " min";
    }
}
