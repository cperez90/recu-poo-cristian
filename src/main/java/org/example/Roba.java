package org.example;

public class Roba extends Producte<Integer> implements Descomptable {

    private Talla talla;

    public Roba(Integer codi, String nom, double preuBase, Talla talla) {
        super(codi, nom, preuBase);
        this.talla = talla;
    }

    @Override
    public double aplicarDescompte() {
        if (talla == Talla.XXL) {
            return getPreuBase() * 0.80;
        } else if (talla == Talla.XL) {
            return getPreuBase() * 0.90;
        }
        return getPreuBase();
    }

    @Override
    public String toString() {
        return "Roba: codi =" + getCodi() +
                ", nom ='" + getNom() + "'" +
                ", preuBase =" + getPreuBase() +
                ", talla =" + talla;
    }
}
