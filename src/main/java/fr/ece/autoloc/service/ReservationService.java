package fr.ece.autoloc.service;

import fr.ece.autoloc.domain.Reservation;
import fr.ece.autoloc.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository repo;

    public ReservationService(ReservationRepository repo) {
        this.repo = repo;
    }

    public List<Reservation> findAll() {
        return repo.findAll();
    }

    public Reservation findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Reservation save(Reservation r) {
        return repo.save(r);
    }

    public Reservation update(Long id, Reservation modifiee) {
        Reservation r = repo.findById(id).orElseThrow();
        r.setDateDebut(modifiee.getDateDebut());
        r.setDateFin(modifiee.getDateFin());
        r.setStatut(modifiee.getStatut());
        r.setClient(modifiee.getClient());
        r.setVehicule(modifiee.getVehicule());
        return repo.save(r);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}