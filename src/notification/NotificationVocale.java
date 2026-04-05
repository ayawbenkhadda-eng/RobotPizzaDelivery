package notification;

import model.Client;
import model.Commande;

public class NotificationVocale implements Notification {
    
    @Override
    public void envoyer(Client client, String message) {
        System.out.println("[VOCAL] Message robot a " + client.getNom());
        System.out.println("   *Voix robotique*: " + message);
    }
    
    @Override
    public void notifierDepart(Commande commande) {
        String message = "Bip bop! Je suis en route avec votre pizza. " +
                        "Temps de livraison estime: 15 a 20 minutes. Bip!";
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierArrivee(Commande commande) {
        String message = "Bip bop! J'arrive dans deux minutes avec votre pizza chaude! " +
                        "Preparez la monnaie. Bip bip!";
        envoyer(commande.getClient(), message);
    }
    
    @Override
    public void notifierEchec(Commande commande, String raison) {
        String message = "Bip bop... Erreur systeme. " + raison + 
                        ". Pizza non livree. Remboursement en cours. Biiip.";
        envoyer(commande.getClient(), message);
    }
}