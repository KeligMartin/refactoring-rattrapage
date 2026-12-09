package fr.efrei.cafe;

/** Recette signature : cappuccino, un sirop vanille, cannelle. */
public class CappuccinoVanille extends Boisson {

    public CappuccinoVanille() {
        super("CAPPUCCINO");
        siropVanille = 1;
        cannelle = true;
    }

    @Override
    public double getPrix() {
        return super.getPrix() - 0.30;
    }

    @Override
    public String getDescription() {
        return "Cappuccino Vanille " + taille + " (signature)";
    }
}
