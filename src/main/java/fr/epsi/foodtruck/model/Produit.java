package fr.epsi.foodtruck.model;

import java.util.ArrayList;
import java.util.List;

public class Produit extends Article {

    private ArrayList<Supplement> supplements = new ArrayList<>();

    public Produit(String nom, double prix, Supplement... supplement) {
        super(nom, prix);
        supplements.addAll(List.of(supplement));
    }

    public ArrayList<Supplement> getSupplements() {
        return supplements;
    }

    public void addSupplements(Supplement... supplement) {
        supplements.addAll(List.of(supplement));
    }

}
