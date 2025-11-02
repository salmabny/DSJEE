package com.esb.gestioncommande.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import jakarta.persistence.*;

import com.esb.gestioncommande.Model.CommandeStatus;

@Entity
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateCommande;
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private com.esb.gestioncommande.Model.CommandeStatus status;

    @ManyToOne
    @JoinColumn(name="id_client")
    private Client client;

   

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDate dateCommande) { this.dateCommande = dateCommande; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public com.esb.gestioncommande.Model.CommandeStatus getStatus() { return status; }
    public void setStatus(com.esb.gestioncommande.Model.CommandeStatus status) { this.status = status; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    
}
