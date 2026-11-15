package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Equipement;
import fr.ece.autoloc.repository.EquipementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipementService {

    private final EquipementRepository repo;

    public EquipementService(EquipementRepository repo) {
        this.repo = repo;
    }

    public List<Equipement> findAll() {
        return repo.findAll();
    }

    public Equipement findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Equipement save(Equipement e) {
        return repo.save(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

