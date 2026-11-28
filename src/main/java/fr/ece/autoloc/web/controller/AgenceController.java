package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Agence;
import fr.ece.autoloc.service.AgenceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agences")
public class AgenceController {

    private final AgenceService service;

    public AgenceController(AgenceService service) {
        this.service = service;
    }

    @GetMapping
    public List<Agence> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Agence getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Agence create(@RequestBody Agence agence) {
        return service.save(agence);
    }

    @PutMapping("/{id}")
    public java.util.Map<String, Agence> update(@PathVariable Long id, @RequestBody Agence agence) {
        return service.update(id, agence);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
