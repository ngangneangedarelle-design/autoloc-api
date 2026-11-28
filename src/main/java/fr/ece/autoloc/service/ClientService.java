package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Client;
import fr.ece.autoloc.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClientService {

    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public List<Client> findAll() {
        return repo.findAll();
    }

    public Client save(Client c) {
        if (c.getDateInscription() == null) {
            c.setDateInscription(LocalDate.now());
        }
        return repo.save(c);
    }

    public Client update(Long id, Client clientModifie) {
        Client c = repo.findById(id).orElseThrow();
        c.setNom(clientModifie.getNom());
        c.setPrenom(clientModifie.getPrenom());
        c.setEmail(clientModifie.getEmail());
        c.setTelephone(clientModifie.getTelephone());
        c.setNumPermis(clientModifie.getNumPermis());
        if (clientModifie.getDateInscription() != null) {
            c.setDateInscription(clientModifie.getDateInscription());
        }
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Client findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}