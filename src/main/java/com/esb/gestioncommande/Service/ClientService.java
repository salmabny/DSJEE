package com.esb.gestioncommande.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.esb.gestioncommande.Entity.Client;
import com.esb.gestioncommande.Repository.ClientRepository;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepo;

    public Client addClient(Client client) {
        return clientRepo.save(client);
    }

    public List<Client> listClients() {
        return clientRepo.findAll();
    }

    public Client getClientById(Long id) {
        return clientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
    }

    public Client updateClient(Long id, Client updatedClient) {
        Client client = getClientById(id);
        client.setNom(updatedClient.getNom());
        client.setEmail(updatedClient.getEmail());
        client.setTelephone(updatedClient.getTelephone());
        return clientRepo.save(client);
    }

    public void deleteClient(Long id) {
        clientRepo.deleteById(id);
    }
}
