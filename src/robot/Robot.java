package robot;

import model.*;
import navigation.*;
import notification.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Robot {
    private String nom;
    private Position positionActuelle;
    private List<Commande> commandesEnCours;
    private List<Notification> systemesNotification;
    private Random random;
    
    public Robot(String nom, Position positionInitiale) {
        this.nom = nom;
        this.positionActuelle = positionInitiale;
        this.commandesEnCours = new ArrayList<>();
        this.systemesNotification = new ArrayList<>();
        this.random = new Random();
        
        // Initialiser les systemes de notification
        systemesNotification.add(new NotificationSMS());
        systemesNotification.add(new NotificationEmail());
        systemesNotification.add(new NotificationVocale());
    }
    
    public void prendreCommande(Commande commande) {
        commandesEnCours.add(commande);
        System.out.println("\n[ROBOT] " + nom + " a pris la commande #" + commande.getId());
        System.out.println("   " + commande);
    }
    
    public void livrer(Commande commande) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("[LIVRAISON] DEBUT - Commande #" + commande.getId());
        System.out.println("=".repeat(60));
        
        // Creer le trajet
        Position destination = genererPositionAleatoire();
        Trajet trajet = new Trajet(positionActuelle, destination);
        
        // Ajouter des obstacles aleatoires
        ajouterObstaclesAleatoires(trajet);
        
        System.out.println("\n[TRAJET] " + trajet);
        System.out.println("[OPTIMISATION] " + trajet.optimiserTrajet());
        
        // Afficher les obstacles
        if (!trajet.getObstacles().isEmpty()) {
            System.out.println("\n[ALERTE] OBSTACLES DETECTES:");
            for (Obstacle obs : trajet.getObstacles()) {
                System.out.println("   - " + obs);
            }
        }
        
        // Notifier le depart
        commande.setStatut("en livraison");
        notifierTous(n -> n.notifierDepart(commande));
        
        // Simuler la livraison
        System.out.println("\n[DEPLACEMENT] Robot en route...");
        simulerDeplacement(trajet);
        
        // Verifier si la livraison reussit
        if (livraisonReussie(trajet)) {
            // Notifier l'arrivee
            notifierTous(n -> n.notifierArrivee(commande));
            
            // Livraison reussie
            commande.setStatut("livree");
            positionActuelle = destination;
            commandesEnCours.remove(commande);
            
            System.out.println("\n[SUCCES] LIVRAISON REUSSIE!");
            System.out.println("   Pizza livree a " + commande.getClient().getNom());
            System.out.println("   Nouvelle position: " + positionActuelle);
        } else {
            // Livraison echouee
            String raison = genererRaisonEchec();
            commande.setStatut("echouee");
            notifierTous(n -> n.notifierEchec(commande, raison));
            
            System.out.println("\n[ECHEC] LIVRAISON ECHOUEE!");
            System.out.println("   Raison: " + raison);
        }
        
        System.out.println("=".repeat(60) + "\n");
    }
    
    private void ajouterObstaclesAleatoires(Trajet trajet) {
        String[] typesObstacles = {
            "Chat enerve", 
            "Cone de chantier", 
            "Embouteillage",
            "Pieton distrait",
            "Nid de poule"
        };
        
        int nbObstacles = random.nextInt(3); // 0 a 2 obstacles
        
        for (int i = 0; i < nbObstacles; i++) {
            String type = typesObstacles[random.nextInt(typesObstacles.length)];
            Position posObs = genererPositionAleatoire();
            int difficulte = random.nextInt(5) + 1; // 1 a 5
            
            trajet.ajouterObstacle(new Obstacle(type, posObs, difficulte));
        }
    }
    
    private Position genererPositionAleatoire() {
        double x = random.nextDouble() * 20; // 0 a 20 km
        double y = random.nextDouble() * 20;
        return new Position(x, y);
    }
    
    private void simulerDeplacement(Trajet trajet) {
        int progression = 0;
        System.out.print("   Progression: [");
        
        while (progression <= 100) {
            System.out.print("=");
            try {
                Thread.sleep(50); // Pause pour effet visuel
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            progression += 10;
        }
        System.out.println("] 100%");
    }
    
    private boolean livraisonReussie(Trajet trajet) {
        // 90% de chances de succes si pas d'obstacles
        // Diminue avec le nombre d'obstacles
        int chancesSucces = 90 - (trajet.getObstacles().size() * 15);
        return random.nextInt(100) < Math.max(chancesSucces, 50);
    }
    
    private String genererRaisonEchec() {
        String[] raisons = {
            "Adresse introuvable",
            "Chat a vole la pizza",
            "Client absent",
            "Route bloquee",
            "Panne de batterie du robot"
        };
        return raisons[random.nextInt(raisons.length)];
    }
    
    // Interface fonctionnelle pour notifier tous les systemes
    @FunctionalInterface
    interface ActionNotification {
        void executer(Notification n);
    }
    
    private void notifierTous(ActionNotification action) {
        System.out.println("\n[NOTIFICATIONS]");
        for (Notification notif : systemesNotification) {
            action.executer(notif);
        }
    }
    
    public void afficherStatut() {
        System.out.println("\n[STATUT] Robot " + nom);
        System.out.println("   Position: " + positionActuelle);
        System.out.println("   Commandes en cours: " + commandesEnCours.size());
    }
    
    public String getNom() {
        return nom;
    }
    
    public Position getPositionActuelle() {
        return positionActuelle;
    }
}