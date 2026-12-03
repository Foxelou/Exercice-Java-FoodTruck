package fr.epsi.foodtruck.model;

public abstract class CodePromo {
    private String code;
    protected double reductionValue;

    public CodePromo(double reductionValue, String code) {
        this.reductionValue = reductionValue;
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public abstract double reduction(double prix);

}

