package model;

import navigation.Position;

public class Obstacle {
    private String type; // "chat énervé", "cône de chantier", "embouteillage"
    private Position position;
    private int difficulte; // 1-10
    
    public Obstacle(String type, Position position, int difficulte) {
        this.type = type;
        this.position = position;
        this.difficulte = difficulte;
    }
    
    public String getType() {
        return type;
    }
    
    public Position getPosition() {
        return position;
    }
    
    public int getDifficulte() {
        return difficulte;
    }
    
    @Override
    public String toString() {
        return type + " à " + position + " (difficulté: " + difficulte + ")";
    }
}