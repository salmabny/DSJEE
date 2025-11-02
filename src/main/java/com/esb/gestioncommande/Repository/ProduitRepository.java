package com.esb.gestioncommande.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esb.gestioncommande.Entity.Produit;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {}
