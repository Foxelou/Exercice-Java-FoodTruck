package fr.epsi.foodtruck.model;

import java.util.ArrayList;

public class ProduitCommande {
    private Produit produit;
    private ArrayList<Supplement> supplements = new ArrayList<>();

    public ProduitCommande(Produit produit, ArrayList<Supplement> supplements) {
        this.produit = produit;
        this.supplements = supplements;
    }

    public Produit getProduit() {
        return produit;
    }

    public ArrayList<Supplement> getSupplements() {
        return supplements;
    }

    public double getPrix() {
        double prixProduit = produit.getPrix();
        double prixSupplements = 0;
        for (Supplement supplement : getSupplements()) {
            prixSupplements = prixSupplements + supplement.getPrix();
        }

        return prixProduit + prixSupplements;
    }
}
