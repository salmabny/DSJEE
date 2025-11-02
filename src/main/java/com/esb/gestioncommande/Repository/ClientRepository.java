package com.esb.gestioncommande.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.esb.gestioncommande.Entity.Client;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {}
