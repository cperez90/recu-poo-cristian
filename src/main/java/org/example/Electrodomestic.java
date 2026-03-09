package org.example;

public class Electrodomestic extends Producte<String> implements Descomptable {

    private double consumEnergetic;

    public Electrodomestic(String codi, String nom, double preuBase, double consumEnergetic) {
        super(codi, nom, preuBase);
        this.consumEnergetic = consumEnergetic;
    }

    @Override
    public double aplicarDescompte() {
        if (consumEnergetic > 500) {
            return getPreuBase() * 0.90;
        }
        return getPreuBase();
    }

    @Override
    public String toString() {
        return  "Electrodomestic: codi ='" + getCodi() + "'" +
                ", nom ='" + getNom() + "'" +
                ", preuBase =" + getPreuBase() +
                ", consumEnergetic =" + consumEnergetic;
    }
}
