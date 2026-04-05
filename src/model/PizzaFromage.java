package model;

public class PizzaFromage extends Pizza {
    private static final double PRIX_BASE = 8.0;
    
    public PizzaFromage(String taille) {
        super("Pizza Fromage", taille, PRIX_BASE);
        ajouterGarniture("Mozzarella");
        ajouterGarniture("Cheddar");
        ajouterGarniture("Parmesan");
    }
    
    @Override
    public double calculerPrix() {
        double prix = getPrixBase() * getMultiplicateurTaille();
        
        // Fromage supplémentaire coûte 2€
        if (hasFromageSupplementaire()) {
            prix += 2.0;
        }
        
        // Chaque garniture supplémentaire coûte 1€
        int garnituresSupp = Math.max(0, getGarnitures().size() - 3);
        prix += garnituresSupp * 1.0;
        
        return prix;
    }
}