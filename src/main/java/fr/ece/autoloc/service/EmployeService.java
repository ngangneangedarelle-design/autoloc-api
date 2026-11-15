package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Employe;
import fr.ece.autoloc.repository.EmployeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeService {

    private final EmployeRepository repo;

    public EmployeService(EmployeRepository repo) {
        this.repo = repo;
    }

    public List<Employe> findAll() {
        return repo.findAll();
    }

    public Employe findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employe save(Employe e) {
        return repo.save(e);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
