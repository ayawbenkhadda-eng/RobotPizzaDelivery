package navigation;

public class Position {
    private double x;
    private double y;
    
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public double getX() {
        return x;
    }
    
    public double getY() {
        return y;
    }
    
    // Calcule la distance euclidienne entre deux positions
    public double distanceVers(Position autre) {
        double dx = this.x - autre.x;
        double dy = this.y - autre.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    @Override
    public String toString() {
        return "(" + String.format("%.1f", x) + ", " + String.format("%.1f", y) + ")";
    }
}