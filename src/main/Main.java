package main;

import model.*;
import navigation.Position;
import robot.Robot;

public class Main {
    public static void main(String[] args) {
        System.out.println("   SYSTEME DE LIVRAISON ROBOT - AMOA PIZZERIA");
 // Creer le robot
        Robot robot = new Robot("PizzaBot-3000", new Position(0, 0));
        System.out.println("Robot initialise: " + robot.getNom());
        
        // Creer des clients
        Client client1 = new Client("Alice Dubois", "12 Rue de la Paix, Rabat", 
                                    "+212 6 12 34 56 78", "alice@email.com");
        Client client2 = new Client("Bob Martin", "45 Avenue Mohammed V, Rabat", 
                                    "+212 6 98 76 54 32", "bob@email.com");
        Client client3 = new Client("Charlie Bernard", "7 Boulevard Hassan II, Rabat", 
                                    "+212 6 55 44 33 22", "charlie@email.com");
        
        System.out.println("\nClients crees:");
        System.out.println("   - " + client1.getNom());
        System.out.println("   - " + client2.getNom());
        System.out.println("   - " + client3.getNom());
        
        // Creer des pizzas avec personnalisation
        System.out.println("\n------------------------------------------------------------");
        System.out.println("CREATION DES COMMANDES");
        System.out.println("------------------------------------------------------------");
        
        // Commande 1: Pizza Fromage
        Pizza pizza1 = new PizzaFromage("grande");
        pizza1.setFromageSupplementaire(true);
        pizza1.ajouterGarniture("Basilic");
        Commande commande1 = new Commande(pizza1, client1);
        System.out.println("\n" + commande1);
        
        // Commande 2: Pizza Vegetarienne
        Pizza pizza2 = new PizzaVegetarienne("moyenne");
        pizza2.ajouterGarniture("Roquette");
        pizza2.ajouterGarniture("Artichauts");
        Commande commande2 = new Commande(pizza2, client2);
        System.out.println(commande2);
        
        // Commande 3: Pizza Pepperoni
        Pizza pizza3 = new PizzaPepperoni("petite");
        Commande commande3 = new Commande(pizza3, client3);
        System.out.println(commande3);
        
        // Le robot prend les commandes
        System.out.println("\n------------------------------------------------------------");
        System.out.println("PRISE EN CHARGE PAR LE ROBOT");
        System.out.println("------------------------------------------------------------");
        
        robot.prendreCommande(commande1);
        robot.prendreCommande(commande2);
        robot.prendreCommande(commande3);
        
        robot.afficherStatut();
        
        // Livrer les commandes
        System.out.println("\n============================================================");
        System.out.println("DEBUT DES LIVRAISONS");
        System.out.println("============================================================");
        
        try {
            Thread.sleep(1000);
            robot.livrer(commande1);
            
            Thread.sleep(1000);
            robot.livrer(commande2);
            
            Thread.sleep(1000);
            robot.livrer(commande3);
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Afficher le statut final
        robot.afficherStatut();
        
        System.out.println("\n============================================================");
        System.out.println("              PROGRAMME TERMINE AVEC SUCCES");
        System.out.println("============================================================");
    }
}