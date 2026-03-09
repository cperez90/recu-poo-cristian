package org.example;

public abstract class Producte<T> implements Comparable<Producte<T>> {

    private T codi;
    private String nom;
    private double preuBase;

    public Producte(T codi, String nom, double preuBase) {
        this.codi = codi;
        this.nom = nom;
        this.preuBase = preuBase;
    }

    public T getCodi() {
        return codi;
    }

    public String getNom() {
        return nom;
    }

    public double getPreuBase() {
        return preuBase;
    }

    @Override
    public int compareTo(Producte<T> altre) {
        return Double.compare(this.preuBase, altre.preuBase);
    }

    @Override
    public abstract String toString();
}
