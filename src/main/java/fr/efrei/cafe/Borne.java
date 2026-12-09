package fr.efrei.cafe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * La borne de commande du Café du Campus.
 * <p>
 * Le client compose son panier (5 boissons au plus), ajoute des suppléments à la dernière boisson ajoutée,
 * puis paie. La borne imprime alors le ticket et met à jour le bilan de la journée.
 */
public class Borne {

    public static int compteur = 0;
    public static double chiffreAffaires = 0;
    public static Map<String, Integer> ventes = new HashMap<String, Integer>();

    private List<Boisson> panier = new ArrayList<Boisson>();

    public void nouvelleCommande() {
        panier.clear();
        System.out.println();
        System.out.println(">>> Nouvelle commande");
    }

    public boolean ajouterBoisson(String code, String taille) {
        if (panier.size() >= 5) {
            System.out.println("Refusé : 5 boissons maximum par commande");
            return false;
        }
        if (!taille.equals("S") && !taille.equals("M") && !taille.equals("L")) {
            System.out.println("Refusé : taille inconnue " + taille);
            return false;
        }
        Boisson b;
        switch (code) {
            case "ESPRESSO":
            case "ALLONGE":
            case "CAPPUCCINO":
            case "LATTE":
            case "CHOCOLAT":
            case "THE":
                b = new Boisson(code);
                break;
            case "LATTE_CARAMEL_AVOINE":
                if (Stock.laitAvoine < 1 || Stock.siropCaramel < 1) {
                    System.out.println("Refusé : rupture de stock pour la recette " + code);
                    return false;
                }
                Stock.laitAvoine--;
                Stock.siropCaramel--;
                b = new LatteCaramelAvoine();
                break;
            case "MOCHA":
                if (Stock.chantilly < 1) {
                    System.out.println("Refusé : rupture de stock pour la recette " + code);
                    return false;
                }
                Stock.chantilly--;
                b = new Mocha();
                break;
            case "CAPPUCCINO_VANILLE":
                if (Stock.siropVanille < 1) {
                    System.out.println("Refusé : rupture de stock pour la recette " + code);
                    return false;
                }
                Stock.siropVanille--;
                b = new CappuccinoVanille();
                break;
            default:
                System.out.println("Refusé : boisson inconnue " + code);
                return false;
        }
        if (b.type.equals("ESPRESSO") && !taille.equals("S")) {
            System.out.println("Refusé : l'espresso n'existe qu'en taille S");
            return false;
        }
        if (b.type.equals("ALLONGE") && taille.equals("L")) {
            System.out.println("Refusé : l'allongé n'existe pas en taille L");
            return false;
        }
        b.taille = taille;
        panier.add(b);
        System.out.println("Ajouté : " + b.getDescription());
        return true;
    }

    /** Ajoute un supplément à la dernière boisson du panier. */
    public boolean ajouterSupplement(String supplement) {
        if (panier.isEmpty()) {
            System.out.println("Refusé : aucune boisson dans le panier");
            return false;
        }
        Boisson b = panier.get(panier.size() - 1);
        if (b instanceof LatteCaramelAvoine || b instanceof Mocha || b instanceof CappuccinoVanille) {
            System.out.println("Refusé : une recette signature ne se modifie pas");
            return false;
        }
        switch (supplement) {
            case "LAIT_AVOINE":
                if (b.type.equals("ESPRESSO")) {
                    System.out.println("Refusé : pas de lait dans un espresso");
                    return false;
                }
                if (b.laitAvoine) {
                    System.out.println("Refusé : lait d'avoine déjà ajouté");
                    return false;
                }
                if (Stock.laitAvoine <= 0) {
                    System.out.println("Refusé : rupture de lait d'avoine");
                    return false;
                }
                Stock.laitAvoine--;
                b.laitAvoine = true;
                break;
            case "EXTRA_SHOT":
                if (b.type.equals("THE") || b.type.equals("CHOCOLAT")) {
                    System.out.println("Refusé : pas d'extra shot dans un " + b.getNom());
                    return false;
                }
                if (b.extraShots >= 2) {
                    System.out.println("Refusé : 2 extra shots maximum");
                    return false;
                }
                b.extraShots++;
                break;
            case "SIROP_VANILLE":
                if (b.siropVanille + b.siropCaramel >= 3) {
                    System.out.println("Refusé : 3 sirops maximum");
                    return false;
                }
                if (Stock.siropVanille <= 0) {
                    System.out.println("Refusé : rupture de sirop vanille");
                    return false;
                }
                Stock.siropVanille--;
                b.siropVanille++;
                break;
            case "SIROP_CARAMEL":
                if (b.siropVanille + b.siropCaramel >= 3) {
                    System.out.println("Refusé : 3 sirops maximum");
                    return false;
                }
                if (Stock.siropCaramel <= 0) {
                    System.out.println("Refusé : rupture de sirop caramel");
                    return false;
                }
                Stock.siropCaramel--;
                b.siropCaramel++;
                break;
            case "CHANTILLY":
                if (b.type.equals("ESPRESSO") || b.type.equals("ALLONGE") || b.type.equals("THE")) {
                    System.out.println("Refusé : pas de chantilly sur un " + b.getNom());
                    return false;
                }
                if (b.chantilly) {
                    System.out.println("Refusé : chantilly déjà ajoutée");
                    return false;
                }
                if (Stock.chantilly <= 0) {
                    System.out.println("Refusé : rupture de chantilly");
                    return false;
                }
                Stock.chantilly--;
                b.chantilly = true;
                break;
            case "CANNELLE":
                if (b.cannelle) {
                    System.out.println("Refusé : cannelle déjà ajoutée");
                    return false;
                }
                b.cannelle = true;
                break;
            default:
                System.out.println("Refusé : supplément inconnu " + supplement);
                return false;
        }
        System.out.println("  + " + b.getDescription());
        return true;
    }

    /**
     * Paie la commande et imprime le ticket.
     *
     * @param heure        heure de la commande (0 à 23)
     * @param moyen        CB, ESPECES ou SANS_CONTACT
     * @param montantDonne utilisé seulement pour les espèces
     */
    public boolean payer(int heure, String moyen, double montantDonne) {
        if (panier.isEmpty()) {
            System.out.println("Refusé : panier vide");
            return false;
        }
        boolean happyHour = heure >= 15 && heure < 16;

        double total = 0;
        double remise = 0;
        List<String> lignes = new ArrayList<String>();
        for (Boisson b : panier) {
            double prix = b.getPrix();
            if (happyHour && !(b instanceof LatteCaramelAvoine || b instanceof Mocha || b instanceof CappuccinoVanille)) {
                double reduction = Math.round(b.getPrixBase() * 0.20 * 100.0) / 100.0;
                prix = prix - reduction;
                remise = remise + reduction;
            }
            prix = Math.round(prix * 100.0) / 100.0;
            total = total + prix;
            lignes.add(String.format(Locale.FRANCE, "%-40s%7.2f €", b.getDescription(), prix));
        }
        total = Math.round(total * 100.0) / 100.0;

        String paiement;
        if (moyen.equals("ESPECES")) {
            if (montantDonne < total) {
                System.out.println(String.format(Locale.FRANCE, "Refusé : montant insuffisant (%.2f € pour %.2f €)", montantDonne, total));
                return false;
            }
            double rendu = Math.round((montantDonne - total) * 100.0) / 100.0;
            paiement = String.format(Locale.FRANCE, "Espèces %.2f €, rendu %.2f €", montantDonne, rendu);
        } else if (moyen.equals("CB")) {
            paiement = "Carte bancaire";
        } else if (moyen.equals("SANS_CONTACT")) {
            if (total > 20) {
                System.out.println("Refusé : plafond sans contact de 20 € dépassé");
                return false;
            }
            paiement = "Sans contact";
        } else {
            System.out.println("Refusé : moyen de paiement inconnu " + moyen);
            return false;
        }

        compteur++;
        String numero = "A" + String.format("%03d", compteur);
        chiffreAffaires = chiffreAffaires + total;
        for (Boisson b : panier) {
            String nom = b.getDescription().contains("(signature)") ? b.getDescription().substring(0, b.getDescription().indexOf(" " + b.taille)) : b.getNom();
            ventes.put(nom, ventes.getOrDefault(nom, 0) + 1);
        }

        System.out.println("=============== CAFÉ DU CAMPUS ===============");
        System.out.println("Commande " + numero + " - " + heure + "h" + (happyHour ? " - HAPPY HOUR" : ""));
        for (int i = 0; i < lignes.size(); i++) {
            System.out.println((i + 1) + ". " + lignes.get(i));
        }
        System.out.println("----------------------------------------------");
        if (remise > 0) {
            System.out.println(String.format(Locale.FRANCE, "%-43s%7.2f €", "dont happy hour", -remise));
        }
        System.out.println(String.format(Locale.FRANCE, "%-43s%7.2f €", "TOTAL", total));
        System.out.println(paiement);
        System.out.println("==============================================");
        panier.clear();
        return true;
    }

    public void afficherBilan() {
        System.out.println();
        System.out.println("=============== BILAN DE LA JOURNÉE ===============");
        System.out.println("Commandes       : " + compteur);
        System.out.println(String.format(Locale.FRANCE, "Chiffre d'aff.  : %.2f €", chiffreAffaires));
        String[] ordre = {"Espresso", "Allongé", "Cappuccino", "Latte", "Chocolat chaud", "Thé",
                "Latte Caramel Avoine", "Mocha", "Cappuccino Vanille"};
        for (String nom : ordre) {
            if (ventes.containsKey(nom)) {
                System.out.println(String.format("  %-22s x%d", nom, ventes.get(nom)));
            }
        }
        System.out.println("Stock restant   : avoine " + Stock.laitAvoine + ", vanille " + Stock.siropVanille
                + ", caramel " + Stock.siropCaramel + ", chantilly " + Stock.chantilly);
        System.out.println("===================================================");
    }
}
