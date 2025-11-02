package com.esb.gestioncommande.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.esb.gestioncommande.Entity.Produit;
import com.esb.gestioncommande.Repository.ProduitRepository;

@Service
public class ProduitService {
    @Autowired
    private ProduitRepository produitRepo;

    public Produit addProduit(Produit produit) {
        return produitRepo.save(produit);
    }

    public List<Produit> listProduits() {
        return produitRepo.findAll();
    }

    public Produit getProduitById(Long id) {
        return produitRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
    }

    public Produit updateProduit(Long id, Produit updatedProduit) {
        Produit produit = getProduitById(id);
        produit.setNom(updatedProduit.getNom());
        produit.setDescription(updatedProduit.getDescription());
        produit.setPrix(updatedProduit.getPrix());
        produit.setStock(updatedProduit.getStock());
        return produitRepo.save(produit);
    }

    public void deleteProduit(Long id) {
        produitRepo.deleteById(id);
    }
}