package fr.efrei.cafe;

/**
 * Une boisson commandée à la borne, avec tous ses suppléments.
 */
public class Boisson {

    public String type; // ESPRESSO, ALLONGE, CAPPUCCINO, LATTE, CHOCOLAT, THE
    public String taille = "S"; // S, M, L

    public boolean laitAvoine;
    public int extraShots;
    public int siropVanille;
    public int siropCaramel;
    public boolean chantilly;
    public boolean cannelle;

    public Boisson(String type) {
        this.type = type;
    }

    /** Prix de la boisson seule, taille comprise. */
    public double getPrixBase() {
        double prix;
        switch (type) {
            case "ESPRESSO":
                prix = 1.80;
                break;
            case "ALLONGE":
                prix = 2.00;
                break;
            case "CAPPUCCINO":
                prix = 3.20;
                break;
            case "LATTE":
                prix = 3.50;
                break;
            case "CHOCOLAT":
                prix = 3.00;
                break;
            case "THE":
                prix = 2.50;
                break;
            default:
                throw new IllegalArgumentException("Boisson inconnue : " + type);
        }
        if (taille.equals("M")) {
            prix = prix + 0.50;
        } else if (taille.equals("L")) {
            prix = prix + 0.90;
        }
        return prix;
    }

    public double getPrixSupplements() {
        double prix = 0;
        if (laitAvoine) prix = prix + 0.50;
        prix = prix + extraShots * 0.70;
        prix = prix + siropVanille * 0.40;
        prix = prix + siropCaramel * 0.40;
        if (chantilly) prix = prix + 0.60;
        // la cannelle est offerte
        return prix;
    }

    public double getPrix() {
        return getPrixBase() + getPrixSupplements();
    }

    public String getNom() {
        switch (type) {
            case "ESPRESSO":
                return "Espresso";
            case "ALLONGE":
                return "Allongé";
            case "CAPPUCCINO":
                return "Cappuccino";
            case "LATTE":
                return "Latte";
            case "CHOCOLAT":
                return "Chocolat chaud";
            case "THE":
                return "Thé";
            default:
                return "???";
        }
    }

    public String getDescription() {
        String d = getNom() + " " + taille;
        if (laitAvoine) d = d + ", lait d'avoine";
        if (extraShots == 1) d = d + ", extra shot";
        if (extraShots > 1) d = d + ", extra shot x" + extraShots;
        if (siropVanille == 1) d = d + ", sirop vanille";
        if (siropVanille > 1) d = d + ", sirop vanille x" + siropVanille;
        if (siropCaramel == 1) d = d + ", sirop caramel";
        if (siropCaramel > 1) d = d + ", sirop caramel x" + siropCaramel;
        if (chantilly) d = d + ", chantilly";
        if (cannelle) d = d + ", cannelle";
        return d;
    }
}
