package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.repository.VehiculeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculeService {

    private final VehiculeRepository repo;

    public VehiculeService(VehiculeRepository repo) {
        this.repo = repo;
    }

    public List<Vehicule> findAll() {
        return repo.findAll();
    }

    public Vehicule findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Vehicule save(Vehicule v) {
        return repo.save(v);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
