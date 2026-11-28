package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Paiement;
import fr.ece.autoloc.repository.PaiementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaiementService {

    private final PaiementRepository repo;

    public PaiementService(PaiementRepository repo) {
        this.repo = repo;
    }

    public List<Paiement> findAll() {
        return repo.findAll();
    }

    public Paiement findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Paiement save(Paiement p) {
        return repo.save(p);
    }

    public Paiement update(Long id, Paiement p) {
        Paiement existant = findById(id);
        existant.setMontant(p.getMontant());
        existant.setDatePaiement(p.getDatePaiement());
        existant.setModePaiement(p.getModePaiement());
        existant.setReservation(p.getReservation());
        return repo.save(existant);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}