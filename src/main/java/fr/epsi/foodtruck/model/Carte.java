package fr.epsi.foodtruck.model;

import java.util.ArrayList;
import java.util.List;

public class Carte {

    private ArrayList<Produit> produits = new ArrayList<>();

    public Carte(Produit... produit) {
        this.produits.addAll(List.of(produit));
    }

    public ArrayList<Produit> getProduits() {
        return produits;
    }

}
