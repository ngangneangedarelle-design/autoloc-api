package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Equipement;
import fr.ece.autoloc.service.EquipementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipements")
public class EquipementController {

    private final EquipementService service;

    public EquipementController(EquipementService service) {
        this.service = service;
    }

    @GetMapping
    public List<Equipement> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Equipement getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Equipement create(@RequestBody Equipement equipement) {
        return service.save(equipement);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}