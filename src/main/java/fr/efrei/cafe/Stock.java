package fr.efrei.cafe;

/**
 * Stock des ingrédients comptés en doses. Le café, le lait de vache et le thé ne sont jamais en rupture.
 */
public class Stock {

    public static int laitAvoine;
    public static int siropVanille;
    public static int siropCaramel;
    public static int chantilly;

    public static void remplir() {
        laitAvoine = 6;
        siropVanille = 8;
        siropCaramel = 3;
        chantilly = 4;
    }
}
