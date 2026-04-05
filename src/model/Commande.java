package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Commande {
    private static int compteurId = 1;
    private int id;
    private Pizza pizza; // Composition
    private Client client; // Composition
    private LocalDateTime dateHeure;
    private String statut; // "en préparation", "en livraison", "livrée", "échouée"
    
    public Commande(Pizza pizza, Client client) {
        this.id = compteurId++;
        this.pizza = pizza;
        this.client = client;
        this.dateHeure = LocalDateTime.now();
        this.statut = "en préparation";
    }
    
    public double getPrixTotal() {
        return pizza.calculerPrix();
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public Pizza getPizza() {
        return pizza;
    }
    
    public Client getClient() {
        return client;
    }
    
    public LocalDateTime getDateHeure() {
        return dateHeure;
    }
    
    public String getStatut() {
        return statut;
    }
    
    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return "Commande #" + id + " - " + pizza + " pour " + client.getNom() + 
               " - Prix: " + String.format("%.2f", getPrixTotal()) + "€ - Statut: " + statut +
               " (" + dateHeure.format(formatter) + ")";
    }
}