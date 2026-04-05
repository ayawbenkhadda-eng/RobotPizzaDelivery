package notification;

import model.Client;
import model.Commande;

public class NotificationEmail implements Notification {
    
    @Override
    public void envoyer(Client client, String message) {
        System.out.println("[EMAIL] Envoye a " + client.getEmail());
        System.out.println("   Sujet: Mise a jour de votre commande AMOA Pizza");
        System.out.println("   Message: " + message);
    }
    
    @Override
    public void notifierDepart(Commande commande) {
        String message = "Bonjour " + commande.getClient().getNom() + ",\n" +
                        "Votre commande #" + commande.getId() + " est en route!\n" +
                        "Pizza: " + commande.getPizza().getNom() + "\n" +
                        "Prix total: " + String.format("%.2f", commande.getPrixTotal()) + " EUR";
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierArrivee(Commande commande) {
        String message = "Votre livreur arrive! Preparez-vous a recevoir votre delicieuse pizza.";
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierEchec(Commande commande, String raison) {
        String message = "Nous rencontrons un probleme avec votre commande.\n" +
                        "Raison: " + raison + "\n" +
                        "Nous vous rembourserons integralement.";
        envoyer(commande.getClient(), message);
    }
}