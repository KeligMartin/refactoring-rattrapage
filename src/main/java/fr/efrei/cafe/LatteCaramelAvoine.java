package fr.efrei.cafe;

/** Recette signature : latte, lait d'avoine, un sirop caramel. */
public class LatteCaramelAvoine extends Boisson {

    public LatteCaramelAvoine() {
        super("LATTE");
        laitAvoine = true;
        siropCaramel = 1;
    }

    @Override
    public double getPrix() {
        return super.getPrix() - 0.30;
    }

    @Override
    public String getDescription() {
        return "Latte Caramel Avoine " + taille + " (signature)";
    }
}
