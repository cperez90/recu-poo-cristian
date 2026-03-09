package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Botiga {

    public List<Producte<?>> productes;

    public Botiga() {
        this.productes = new ArrayList<>();
    }

    public void afegirProducte(Producte<?> producte) {
        productes.add(producte);
    }

    public List<Producte<?>> filtrarPerPreuOrdenat(double preu) {
        Predicate<Producte<?>> filtrePreu = p -> p.getPreuBase() < preu;

        return productes.stream()
                .filter(filtrePreu)
                .sorted()
                .collect(Collectors.toList());
    }
}
