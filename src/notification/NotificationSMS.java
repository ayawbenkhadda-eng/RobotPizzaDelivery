package notification;

import model.Client;
import model.Commande;

public class NotificationSMS implements Notification {
    
    @Override
    public void envoyer(Client client, String message) {
        System.out.println("📱 SMS envoyé à " + client.getTelephone() + ": " + message);
    }
    
    @Override
    public void notifierDepart(Commande commande) {
        String message = "Votre pizza est en route! Commande #" + commande.getId() + 
                        ". Temps estimé: 15-20 min.";
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierArrivee(Commande commande) {
        String message = "Votre pizza arrive dans 2 minutes! Commande #" + commande.getId();
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierEchec(Commande commande, String raison) {
        String message = "Désolé, problème avec votre commande #" + commande.getId() + 
                        ". Raison: " + raison + ". Contactez-nous.";
        envoyer(commande.getClient(), message);
    }
}