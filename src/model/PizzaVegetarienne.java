package model;

public class PizzaVegetarienne extends Pizza {
    private static final double PRIX_BASE = 9.0;
    
    public PizzaVegetarienne(String taille) {
        super("Pizza Végétarienne", taille, PRIX_BASE);
        ajouterGarniture("Tomates");
        ajouterGarniture("Poivrons");
        ajouterGarniture("Champignons");
        ajouterGarniture("Olives");
    }
    
    @Override
    public double calculerPrix() {
        double prix = getPrixBase() * getMultiplicateurTaille();
        
        if (hasFromageSupplementaire()) {
            prix += 2.0;
        }
        
        int garnituresSupp = Math.max(0, getGarnitures().size() - 4);
        prix += garnituresSupp * 1.0;
        
        return prix;
    }
}