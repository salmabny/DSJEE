package com.esb.gestioncommande.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.esb.gestioncommande.Entity.Commande;
import com.esb.gestioncommande.Model.CommandeStatus;
import com.esb.gestioncommande.Repository.CommandeRepository;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepo;

    public Commande addCommande(Commande commande) {
        commande.setStatus(CommandeStatus.EN_COURS);
        return commandeRepo.save(commande);
    }

    public List<Commande> listCommandes() {
        return commandeRepo.findAll();
    }

    public Commande getCommandeById(Long id) {
        return commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
    }

    public Commande updateCommande(Long id, Commande updatedCommande) {
        Commande commande = getCommandeById(id);
        commande.setClient(updatedCommande.getClient());
        commande.setDateCommande(updatedCommande.getDateCommande());
        commande.setTotalAmount(updatedCommande.getTotalAmount());
        commande.setStatus(updatedCommande.getStatus());
        return commandeRepo.save(commande);
    }

    public void deleteCommande(Long id) {
        commandeRepo.deleteById(id);
    }

    public List<Commande> listCommandesByStatus(CommandeStatus status) {
        return commandeRepo.findByStatus(status);
    }

    public Commande updateCommandeStatus(Long id, CommandeStatus status) {
        Commande commande = getCommandeById(id);
        commande.setStatus(status);
        return commandeRepo.save(commande);
    }
}
