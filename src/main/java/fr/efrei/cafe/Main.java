package fr.efrei.cafe;

/**
 * Une journée type au Café du Campus. La sortie de ce programme sert de référence : elle ne doit pas changer.
 */
public class Main {

    public static void main(String[] args) {
        Stock.remplir();
        Borne borne = new Borne();

        // 1. Un café vite fait
        borne.nouvelleCommande();
        borne.ajouterBoisson("ESPRESSO", "S");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterBoisson("ESPRESSO", "M");
        borne.payer(8, "SANS_CONTACT", 0);

        // 2. Un latte très chargé
        borne.nouvelleCommande();
        borne.ajouterBoisson("LATTE", "L");
        borne.ajouterSupplement("SIROP_CARAMEL");
        borne.ajouterSupplement("LAIT_AVOINE");
        borne.ajouterSupplement("SIROP_VANILLE");
        borne.ajouterSupplement("SIROP_CARAMEL");
        borne.ajouterSupplement("SIROP_VANILLE");
        borne.ajouterSupplement("CANNELLE");
        borne.ajouterSupplement("LAIT_AVOINE");
        borne.ajouterBoisson("THE", "M");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.ajouterSupplement("LAIT_AVOINE");
        borne.payer(9, "ESPECES", 5);
        borne.payer(9, "ESPECES", 20);

        // 3. Les recettes signatures
        borne.nouvelleCommande();
        borne.ajouterSupplement("CANNELLE");
        borne.ajouterBoisson("LATTE_CARAMEL_AVOINE", "M");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterBoisson("MOCHA", "L");
        borne.ajouterBoisson("CAPPUCCINO_VANILLE", "S");
        borne.ajouterBoisson("FRAPPUCCINO", "M");
        borne.ajouterBoisson("ALLONGE", "L");
        borne.ajouterBoisson("ALLONGE", "M");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.payer(12, "CB", 0);

        // 4. Happy hour : la remise ne porte que sur la boisson, pas sur les suppléments ni sur les signatures
        borne.nouvelleCommande();
        borne.ajouterBoisson("CHOCOLAT", "L");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterSupplement("EXTRA_SHOT");
        borne.ajouterSupplement("SIROP_CARAMEL");
        borne.ajouterBoisson("CAPPUCCINO", "M");
        borne.ajouterSupplement("SIROP_CARAMEL");
        borne.ajouterSupplement("SIROP_VANILLE");
        borne.ajouterBoisson("MOCHA", "S");
        borne.ajouterBoisson("THE", "S");
        borne.payer(15, "CB", 0);

        // 5. Commande de groupe : plafond du sans contact puis limite de 5 boissons
        borne.nouvelleCommande();
        borne.ajouterBoisson("LATTE", "L");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterBoisson("LATTE", "L");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterSupplement("PAILLETTES");
        borne.ajouterBoisson("CAPPUCCINO", "L");
        borne.ajouterSupplement("LAIT_AVOINE");
        borne.ajouterBoisson("CHOCOLAT", "M");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterBoisson("LATTE_CARAMEL_AVOINE", "L");
        borne.ajouterBoisson("CAPPUCCINO_VANILLE", "XL");
        borne.ajouterBoisson("THE", "M");
        borne.ajouterBoisson("ESPRESSO", "S");
        borne.payer(17, "SANS_CONTACT", 0);
        borne.payer(17, "PAYPAL", 0);
        borne.payer(17, "CB", 0);
        borne.payer(17, "CB", 0);

        // 6. Fin de journée : les stocks s'épuisent
        borne.nouvelleCommande();
        borne.payer(18, "CB", 0);
        borne.ajouterBoisson("LATTE_CARAMEL_AVOINE", "S");
        borne.ajouterBoisson("MOCHA", "M");
        borne.ajouterBoisson("CAPPUCCINO", "S");
        borne.ajouterSupplement("CHANTILLY");
        borne.ajouterSupplement("SIROP_CARAMEL");
        borne.ajouterSupplement("SIROP_VANILLE");
        borne.payer(18, "ESPECES", 10);

        borne.afficherBilan();
    }
}
