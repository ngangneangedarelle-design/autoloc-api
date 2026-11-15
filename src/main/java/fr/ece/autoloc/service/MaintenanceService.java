package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Maintenance;
import fr.ece.autoloc.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MaintenanceService {

    private final MaintenanceRepository repo;

    public MaintenanceService(MaintenanceRepository repo) {
        this.repo = repo;
    }

    public List<Maintenance> findAll() {
        return repo.findAll();
    }

    public Maintenance findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Maintenance save(Maintenance m) {
        return repo.save(m);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

