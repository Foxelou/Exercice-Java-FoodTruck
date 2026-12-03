package fr.epsi.foodtruck.model;

import java.util.ArrayList;

public class Commande {
    private int numero;
    private ArrayList<ProduitCommande> produitCommandes = new ArrayList<>();
    private Statut statut;
    private ArrayList<CodePromo> codePromosActivee = new ArrayList<>();

    public Commande(int numero, Statut statut) {
        this.numero = numero;
        this.statut = statut;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public ArrayList<ProduitCommande> getProduitCommandes() {
        return produitCommandes;
    }

    public void addProduitCommande(ProduitCommande produitCommande) {
        getProduitCommandes().add(produitCommande);
    }

    public Statut getStatut() {
        return statut;
    }

    public void setStatut(Statut statut) {
        this.statut = statut;
    }

    public void addCodePromoActivee(CodePromo codePromo) {
        codePromosActivee.add(codePromo);
    }

    public double getPrix() {
        double prix = 0;
        for (ProduitCommande produitCommande : getProduitCommandes()) {
            prix = prix + produitCommande.getPrix();
        }
        double reduction = prix;
        for (CodePromo codePromo : codePromosActivee) {
            reduction -= codePromo.reduction(prix);
        }

        return prix;
    }

}
