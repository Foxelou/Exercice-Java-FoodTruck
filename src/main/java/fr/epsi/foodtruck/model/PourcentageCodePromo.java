package fr.epsi.foodtruck.model;

public class PourcentageCodePromo extends CodePromo{
    public PourcentageCodePromo(double reductionValue, String code) {
        super(reductionValue, code);
    }

    @Override
    public double reduction(double prix) {
        return prix/reductionValue;
    }
}