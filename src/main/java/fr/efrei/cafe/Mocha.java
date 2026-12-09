package fr.efrei.cafe;

/** Recette signature : chocolat chaud, un shot d'espresso, chantilly. */
public class Mocha extends Boisson {

    public Mocha() {
        super("CHOCOLAT");
        extraShots = 1;
        chantilly = true;
    }

    @Override
    public double getPrix() {
        return super.getPrix() - 0.30;
    }

    @Override
    public String getDescription() {
        return "Mocha " + taille + " (signature)";
    }
}
