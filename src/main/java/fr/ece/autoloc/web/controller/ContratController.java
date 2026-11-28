package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Contrat;
import fr.ece.autoloc.service.ContratService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@CrossOrigin("*")
public class ContratController {

    private final ContratService service;

    public ContratController(ContratService service) {
        this.service = service;
    }

    @GetMapping
    public List<Contrat> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Contrat getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Contrat create(@RequestBody Contrat contrat) {
        return service.save(contrat);
    }

    @PutMapping("/{id}")
    public Contrat update(@PathVariable Long id, @RequestBody Contrat contrat) {
        return service.update(id, contrat);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}