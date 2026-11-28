package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Vehicule;
import fr.ece.autoloc.service.VehiculeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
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
    public Vehicule create(@RequestBody Vehicule vehicule, @RequestParam Long agenceId) {
        return service.save(vehicule, agenceId);
    }

    @PutMapping("/{id}")
    public Map<String, Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return service.update(id, vehicule);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

}