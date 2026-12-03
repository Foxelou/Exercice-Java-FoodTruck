package fr.epsi.foodtruck;

import fr.epsi.foodtruck.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome!");

        Supplement fromage = new Supplement("Fromage", 0.8);
        Supplement bacon = new Supplement("Bacon", 1.2);
        Supplement steak = new Supplement("Steak", 2);

        CodePromo flatCodePromo = new FlatCodePromo(5, "TOTO20");
        CodePromo pourcentageCodePromo = new PourcentageCodePromo(5, "MAEL2");
        ArrayList<CodePromo> arrayCodes = new ArrayList<>(List.of(flatCodePromo, pourcentageCodePromo));

        Carte carte = new Carte(
                new Produit("Burger Classique", 6.5, fromage, bacon, steak),
                new Produit("Cheeze Burger", 7.5, fromage, bacon, steak),
                new Produit("Burger Vege", 9, fromage, steak),
                new Produit("Frites", 2.5, fromage),
                new Produit("Soda", 1.5)
        );

        System.out.println("================================");
        carte.getProduits().forEach(p -> {
            System.out.printf("%-22s %-1s€\n", p.getNom(), p.getPrix());
            //System.out.println(p.getNom() + " " + p.getPrix());
            p.getSupplements().forEach(s -> System.out.printf(" - %-18s %-1s€\n", s.getNom(), s.getPrix()));
        });
        System.out.println("================================");

        Scanner scanner = new Scanner(System.in);
        int orderedProduct;
        Commande commande = new Commande(1, Statut.RECU);

        do {
            System.out.println("Que voulez vous commander?, 0 pour finaliser la commande");
            orderedProduct = scanner.nextInt();
            if (orderedProduct < 0 || orderedProduct > carte.getProduits().size()) {
                System.out.println("le produit n'existe pas ");
                return;
            }
            if (orderedProduct != 0) {
                Produit produit = carte.getProduits().get(orderedProduct - 1);

                System.out.println("Vous avez commandé: " + produit.getNom());
                ArrayList<Supplement> choosedSupplements = orderSupplement(scanner, produit.getSupplements());

                ProduitCommande produitCommande = new ProduitCommande(produit, choosedSupplements);
                commande.addProduitCommande(produitCommande);
            }
        }
        while (orderedProduct != 0);
        System.out.println("Montant total = " + commande.getPrix());

        String resultPromo;
        do {
            System.out.println("Voulez-vous utiliser un code de réduction ? (o pour non)");
            resultPromo = scanner.next();

            for (CodePromo codePromo : arrayCodes) {
                if (codePromo.getCode().equals(resultPromo)) {
                    commande.addCodePromoActivee(codePromo);
                    break;
                }
            }
        }
        while (!resultPromo.equals("o"));
    }

    public static ArrayList<Supplement> orderSupplement(Scanner scanner, ArrayList<Supplement> supplements) {
        ArrayList<Supplement> choosedSupplements = new ArrayList<>();

        if (!supplements.isEmpty()) {
            int orderedSupplement;
            do {
                System.out.println("Voulez vous ajouter des suppléments ? [0 pour Non]");
                orderedSupplement = scanner.nextInt();
                if (orderedSupplement < 0 || orderedSupplement > supplements.size()) {
                    System.out.println("valeur non valide");
                    return null;
                }
                if (orderedSupplement != 0) {
                    Supplement supplement = supplements.get(orderedSupplement - 1);
                    choosedSupplements.add(supplement);
                    System.out.println("Vous avez ajouté: 1 " + supplement.getNom());
                }
            } while (orderedSupplement != 0);
        }

        return choosedSupplements;
    }
}