package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Contrat;
import fr.ece.autoloc.repository.ContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratService {

    private final ContratRepository repo;

    public ContratService(ContratRepository repo) {
        this.repo = repo;
    }

    public List<Contrat> findAll() {
        return repo.findAll();
    }

    public Contrat findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Contrat save(Contrat c) {
        return repo.save(c);
    }

    public Contrat update(Long id, Contrat modifie) {
        Contrat c = repo.findById(id).orElseThrow();
        c.setDateSignature(modifie.getDateSignature());
        c.setMontantTotal(modifie.getMontantTotal());
        c.setValide(modifie.isValide());
        c.setReservation(modifie.getReservation());
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

