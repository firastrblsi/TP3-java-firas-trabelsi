package com.sesame.produits;

import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitRepository repository;

    public ProduitController(ProduitRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<Produit>> listerProduits(
            @RequestParam(required = false) String nom) {
        List<Produit> produits = nom == null
                ? repository.findAll()
                : repository.findByNomContaining(nom);
        return ResponseEntity.ok(produits);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> obtenirProduit(@PathVariable Long id) {
        Optional<Produit> produit = repository.findById(id);
        return produit.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produit> creerProduit(@Valid @RequestBody Produit produit) {
        Produit produitEnregistre = repository.save(produit);
        return ResponseEntity.status(HttpStatus.CREATED).body(produitEnregistre);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produit> mettreAJourProduit(
            @PathVariable Long id,
            @Valid @RequestBody Produit produit) {
        Optional<Produit> produitExistant = repository.findById(id);
        if (produitExistant.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Produit produitAMettreAJour = produitExistant.get();
        produitAMettreAJour.setNom(produit.getNom());
        produitAMettreAJour.setPrix(produit.getPrix());
        produitAMettreAJour.setStock(produit.getStock());
        return ResponseEntity.ok(repository.save(produitAMettreAJour));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
