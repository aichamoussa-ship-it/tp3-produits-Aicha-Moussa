
package com.sesame.produits;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitDonnees implements CommandLineRunner {

    private final ProduitRepository repository;

    public InitDonnees(ProduitRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {

        repository.save(new Produit(null, "Stylo", 1.5, 100));

        repository.save(new Produit(null, "Cahier", 3.2, 50));

        repository.save(new Produit(null, "Sac", 45.0, 10));

        System.out.println("Les 3 produits ont été initialisés !");
    }
}
