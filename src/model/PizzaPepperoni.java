package model;

public class PizzaPepperoni extends Pizza {
    private static final double PRIX_BASE = 10.0;
    
    public PizzaPepperoni(String taille) {
        super("Pizza Pepperoni", taille, PRIX_BASE);
        ajouterGarniture("Pepperoni");
        ajouterGarniture("Mozzarella");
    }
    
    @Override
    public double calculerPrix() {
        double prix = getPrixBase() * getMultiplicateurTaille();
        
        if (hasFromageSupplementaire()) {
            prix += 2.0;
        }
        
        int garnituresSupp = Math.max(0, getGarnitures().size() - 2);
        prix += garnituresSupp * 1.0;
        
        return prix;
    }
}