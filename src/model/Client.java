package model;

public class Client {
    private String nom;
    private String adresse;
    private String telephone;
    private String email;
    
    public Client(String nom, String adresse, String telephone, String email) {
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
        this.email = email;
    }
    
    // Getters
    public String getNom() {
        return nom;
    }
    
    public String getAdresse() {
        return adresse;
    }
    
    public String getTelephone() {
        return telephone;
    }
    
    public String getEmail() {
        return email;
    }
    
    @Override
    public String toString() {
        return "Client: " + nom + " - " + adresse;
    }
}