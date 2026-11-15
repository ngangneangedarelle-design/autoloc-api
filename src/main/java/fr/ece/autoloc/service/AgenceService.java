package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.repository.AgenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgenceService {

    private final AgenceRepository repo;

    public AgenceService(AgenceRepository repo) {
        this.repo = repo;
    }

    public List<Agence> findAll() {
        return repo.findAll();
    }

    public Agence findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
