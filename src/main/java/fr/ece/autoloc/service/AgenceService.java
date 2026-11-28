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

    public Agence save(Agence agence) {
        return repo.save(agence);
    }

    public java.util.Map<String, Agence> update(Long id, Agence agence) {
        Agence existante = repo.findById(id).orElse(null);
        if (existante == null) {
            return null;
        }

        // 1. On copie l'ANCIENNE avant de modifier
        Agence ancienne = new Agence();
        ancienne.setIdAgence(existante.getIdAgence());
        ancienne.setNom(existante.getNom());
        ancienne.setVille(existante.getVille());
        ancienne.setAdresse(existante.getAdresse());
        ancienne.setTelephone(existante.getTelephone());

        // 2. On modifie avec les NOUVELLES infos
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        Agence nouvelle = repo.save(existante);

        // 3. On renvoie les 2
        return java.util.Map.of("ancienne", ancienne, "nouvelle", nouvelle);
    }
    public void delete(Long id) {
        repo.deleteById(id);
    }
}