package navigation;

import model.Obstacle;
import java.util.ArrayList;
import java.util.List;

public class Trajet {
    private Position depart;
    private Position arrivee;
    private List<Obstacle> obstacles;
    private double distance;
    private int tempsEstime; // en minutes
    
    public Trajet(Position depart, Position arrivee) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.obstacles = new ArrayList<>();
        this.distance = depart.distanceVers(arrivee);
        this.tempsEstime = calculerTemps();
    }
    
    public void ajouterObstacle(Obstacle obstacle) {
        this.obstacles.add(obstacle);
        // Recalculer le temps avec les obstacles
        this.tempsEstime = calculerTemps();
    }
    
    private int calculerTemps() {
        // Temps de base : 1 minute par unité de distance
        int temps = (int) Math.ceil(distance);
        
        // Ajouter du temps pour chaque obstacle
        for (Obstacle obs : obstacles) {
            temps += obs.getDifficulte();
        }
        
        return temps;
    }
    
    public String optimiserTrajet() {
        if (obstacles.isEmpty()) {
            return "Trajet direct sans obstacles";
        }
        
        StringBuilder resultat = new StringBuilder("Trajet optimisé : ");
        resultat.append(depart).append(" → ");
        
        // Éviter les obstacles
        for (Obstacle obs : obstacles) {
            resultat.append("Éviter ").append(obs.getType()).append(" → ");
        }
        
        resultat.append(arrivee);
        return resultat.toString();
    }
    
    public Position getDepart() {
        return depart;
    }
    
    public Position getArrivee() {
        return arrivee;
    }
    
    public double getDistance() {
        return distance;
    }
    
    public int getTempsEstime() {
        return tempsEstime;
    }
    
    public List<Obstacle> getObstacles() {
        return new ArrayList<>(obstacles);
    }
    
    @Override
    public String toString() {
        return "Trajet de " + depart + " à " + arrivee + 
               " - Distance: " + String.format("%.2f", distance) + " km" +
               " - Temps estimé: " + tempsEstime + " min" +
               " - Obstacles: " + obstacles.size();
    }
}