
package com.sesame.produits;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository repository;

    // Injection du repository par constructeur
    public ProduitController(ProduitRepository repository) {
        this.repository = repository;
    }

    // 1. GET : lister tous les produits ou rechercher par nom
    @GetMapping
    public List<Produit> lister(
            @RequestParam(required = false) String nom) {

        if (nom != null && !nom.isBlank()) {
            return repository.findByNomContainingIgnoreCase(nom);
        }

        return repository.findAll();
    }

    // 2. GET : trouver un produit par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Produit> trouver(@PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 3. POST : créer un produit
    @PostMapping
    public ResponseEntity<Produit> creer(
            @Valid @RequestBody Produit produit) {

        produit.setId(null);

        Produit nouveauProduit = repository.save(produit);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nouveauProduit);
    }

    // 4. PUT : modifier un produit
    @PutMapping("/{id}")
    public ResponseEntity<Produit> modifier(
            @PathVariable Long id,
            @Valid @RequestBody Produit produit) {

        return repository.findById(id)
                .map(produitExistant -> {

                    produitExistant.setNom(produit.getNom());
                    produitExistant.setPrix(produit.getPrix());
                    produitExistant.setStock(produit.getStock());

                    Produit produitModifie =
                            repository.save(produitExistant);

                    return ResponseEntity.ok(produitModifie);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. DELETE : supprimer un produit
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}
