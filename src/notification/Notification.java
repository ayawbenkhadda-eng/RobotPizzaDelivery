package notification;

import model.Client;
import model.Commande;

public interface Notification {
    void envoyer(Client client, String message);
    void notifierDepart(Commande commande);
    void notifierArrivee(Commande commande);
    void notifierEchec(Commande commande, String raison);
}