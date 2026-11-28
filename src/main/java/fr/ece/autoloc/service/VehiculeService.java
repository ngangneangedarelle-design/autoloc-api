package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.repository.AgenceRepository;
import fr.ece.autoloc.repository.VehiculeRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class VehiculeService {

    private final VehiculeRepository repo;
    private final AgenceRepository agenceRepo;

    public VehiculeService(VehiculeRepository repo, AgenceRepository agenceRepo) {
        this.repo = repo;
        this.agenceRepo = agenceRepo;
    }

    public List<Vehicule> findAll() {
        return repo.findAll();
    }

    public Vehicule findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // On a ajouté Long agenceId ici
    public Vehicule save(Vehicule v, Long agenceId) {
        Agence agence = agenceRepo.findById(agenceId).orElse(null);
        v.setAgence(agence);
        return repo.save(v);
    }

    // C'est le update qui manquait, comme pour Agence
    public Map<String, Vehicule> update(Long id, Vehicule nouveau) {
        Vehicule ancienne = repo.findById(id).orElse(null);
        if (ancienne == null) return null;

        ancienne.setMarque(nouveau.getMarque());
        ancienne.setModele(nouveau.getModele());
        ancienne.setImmatriculation(nouveau.getImmatriculation());
        ancienne.setCategorie(nouveau.getCategorie());
        ancienne.setTarifJournalier(nouveau.getTarifJournalier());
        ancienne.setStatut(nouveau.getStatut());

        Vehicule sauvegardee = repo.save(ancienne);

        Map<String, Vehicule> resultat = new HashMap<>();
        resultat.put("ancienne", ancienne);
        resultat.put("nouvelle", sauvegardee);
        return resultat;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
