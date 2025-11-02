package com.esb.gestioncommande.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.esb.gestioncommande.Entity.LigneCommande;
import com.esb.gestioncommande.Service.LigneCommandeService;

@RestController
@RequestMapping("/api/lignes")
public class LigneCommandeController {

    @Autowired
    private LigneCommandeService ligneService;

    @PostMapping
    public LigneCommande addLigne(@RequestBody LigneCommande ligne) {
        return ligneService.addLigne(ligne);
    }

    @GetMapping
    public List<LigneCommande> listLignes() {
        return ligneService.listLignes();
    }

    @GetMapping("/{id}")
    public LigneCommande getLigne(@PathVariable Long id) {
        return ligneService.getLigneById(id);
    }

    @PutMapping("/{id}")
    public LigneCommande updateLigne(@PathVariable Long id, @RequestBody LigneCommande ligne) {
        return ligneService.updateLigne(id, ligne);
    }

    @DeleteMapping("/{id}")
    public String deleteLigne(@PathVariable Long id) {
        ligneService.deleteLigne(id);
        return "Ligne de commande supprimée !";
    }
}
