package fr.ece.autoloc.web.controller;

import fr.ece.autoloc.domain.Paiement;
import fr.ece.autoloc.service.PaiementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/paiements")
@CrossOrigin("*")
public class PaiementController {

    private final PaiementService service;

    public PaiementController(PaiementService service) {
        this.service = service;
    }

    @GetMapping
    public List<Paiement> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Paiement getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public Paiement create(@RequestBody Paiement paiement) {
        return service.save(paiement);
    }

    @PutMapping("/{id}")
    public Paiement update(@PathVariable Long id, @RequestBody Paiement paiement) {
        return service.update(id, paiement);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}