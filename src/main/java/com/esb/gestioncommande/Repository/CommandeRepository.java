package com.esb.gestioncommande.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esb.gestioncommande.Entity.Commande;
import com.esb.gestioncommande.Model.CommandeStatus;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByStatus(CommandeStatus status);
}
