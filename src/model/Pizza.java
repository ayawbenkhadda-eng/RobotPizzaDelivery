package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Pizza {
    private String nom;
    private String taille; // "petite", "moyenne", "grande"
    private List<String> garnitures;
    private boolean fromageSupplementaire;
    private double prixBase;
    
    public Pizza(String nom, String taille, double prixBase) {
        this.nom = nom;
        this.taille = taille;
        this.prixBase = prixBase;
        this.garnitures = new ArrayList<>();
        this.fromageSupplementaire = false;
    }
    
    // Méthode abstraite - polymorphisme
    public abstract double calculerPrix();
    
    // Méthode pour ajouter des garnitures
    public void ajouterGarniture(String garniture) {
        this.garnitures.add(garniture);
    }
    
    // Encapsulation - Getters et Setters
    public String getNom() {
        return nom;
    }
    
    public String getTaille() {
        return taille;
    }
    
    public void setTaille(String taille) {
        this.taille = taille;
    }
    
    public List<String> getGarnitures() {
        return new ArrayList<>(garnitures); // Retourne une copie
    }
    
    public boolean hasFromageSupplementaire() {
        return fromageSupplementaire;
    }
    
    public void setFromageSupplementaire(boolean fromageSupplementaire) {
        this.fromageSupplementaire = fromageSupplementaire;
    }
    
    public double getPrixBase() {
        return prixBase;
    }
    
    protected double getMultiplicateurTaille() {
        switch (taille.toLowerCase()) {
            case "petite":
                return 1.0;
            case "moyenne":
                return 1.5;
            case "grande":
                return 2.0;
            default:
                return 1.0;
        }
    }
    
    @Override
    public String toString() {
        return nom + " (" + taille + ") - Garnitures: " + garnitures + 
               (fromageSupplementaire ? " + Fromage extra" : "");
    }
}