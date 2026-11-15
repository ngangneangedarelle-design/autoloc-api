package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.service.VehiculeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {

    private final VehiculeService service;

    public VehiculeController(VehiculeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Vehicule> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Vehicule getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return service.save(vehicule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

