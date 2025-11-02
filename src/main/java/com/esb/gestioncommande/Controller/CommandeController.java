package com.esb.gestioncommande.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.esb.gestioncommande.Entity.Commande;
import com.esb.gestioncommande.Model.CommandeStatus;
import com.esb.gestioncommande.Service.CommandeService;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    @PostMapping
    public Commande addCommande(@RequestBody Commande commande) {
        return commandeService.addCommande(commande);
    }

    @GetMapping
    public List<Commande> listCommandes() {
        return commandeService.listCommandes();
    }

    @GetMapping("/{id}")
    public Commande getCommande(@PathVariable Long id) {
        return commandeService.getCommandeById(id);
    }

    @PutMapping("/{id}")
    public Commande updateCommande(@PathVariable Long id, @RequestBody Commande commande) {
        return commandeService.updateCommande(id, commande);
    }

    @DeleteMapping("/{id}")
    public String deleteCommande(@PathVariable Long id) {
        commandeService.deleteCommande(id);
        return "Commande supprimée avec succès !";
    }

    @GetMapping("/status/{status}")
    public List<Commande> listCommandesByStatus(@PathVariable CommandeStatus status) {
        return commandeService.listCommandesByStatus(status);
    }

    @PutMapping("/{id}/status")
    public Commande updateStatus(@PathVariable Long id, @RequestParam CommandeStatus status) {
        return commandeService.updateCommandeStatus(id, status);
    }
}
