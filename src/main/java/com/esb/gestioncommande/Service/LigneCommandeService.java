package com.esb.gestioncommande.Service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.esb.gestioncommande.Entity.Commande;
import com.esb.gestioncommande.Entity.LigneCommande;
import com.esb.gestioncommande.Entity.Produit;
import com.esb.gestioncommande.Repository.CommandeRepository;
import com.esb.gestioncommande.Repository.LigneCommandeRepository;
import com.esb.gestioncommande.Repository.ProduitRepository;

@Service
public class LigneCommandeService {

    @Autowired
    private LigneCommandeRepository ligneRepo;

    @Autowired
    private ProduitRepository produitRepo;

    @Autowired
    private CommandeRepository commandeRepo; // <-- Injection du repo de commande

    public LigneCommande addLigne(LigneCommande ligne) {
        Produit produit = produitRepo.findById(ligne.getProduit().getId())
            .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        if (ligne.getQuantite() > produit.getStock()) {
            throw new RuntimeException("Quantité demandée dépasse le stock !");
        }

        produit.setStock(produit.getStock() - ligne.getQuantite());
        produitRepo.save(produit);

        ligne.setProduit(produit);

        Commande commande = commandeRepo.findById(ligne.getCommande().getId())
            .orElseThrow(() -> new RuntimeException("Commande non trouvée"));

        ligne.setCommande(commande);

        return ligneRepo.save(ligne);
    }

    public List<LigneCommande> listLignes() {
        return ligneRepo.findAll();
    }

    public LigneCommande getLigneById(Long id) {
        return ligneRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Ligne de commande non trouvée"));
    }

    public LigneCommande updateLigne(Long id, LigneCommande updatedLigne) {
        LigneCommande ligne = getLigneById(id);
        Produit produit = ligne.getProduit();
        produit.setStock(produit.getStock() + ligne.getQuantite());

        if (updatedLigne.getQuantite() > produit.getStock()) {
            throw new RuntimeException("Quantité demandée dépasse le stock !");
        }

        ligne.setQuantite(updatedLigne.getQuantite());
        ligne.setPrixUnitaire(updatedLigne.getPrixUnitaire());
        ligne.setProduit(updatedLigne.getProduit());
        ligne.setCommande(updatedLigne.getCommande());

        produit.setStock(produit.getStock() - updatedLigne.getQuantite());
        produitRepo.save(produit);

        return ligneRepo.save(ligne);
    }

    public void deleteLigne(Long id) {
        LigneCommande ligne = getLigneById(id);
        Produit produit = ligne.getProduit();
        produit.setStock(produit.getStock() + ligne.getQuantite());
        produitRepo.save(produit);
        ligneRepo.deleteById(id);
    }
}
