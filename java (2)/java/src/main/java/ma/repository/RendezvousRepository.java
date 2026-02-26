package ma.repository;

import ma.entities.classes.RDV;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public interface RendezvousRepository {
    boolean add(RDV rdv);
    boolean update(RDV rdv);
    boolean delete(Long id);
    boolean cancel(Long id);
    RDV findById(Long id);
    List<RDV> findAll();

    List<RDV> findA();
    List<RDV> getRdvTodayFull();
    List<RDV> findAllcan();
    int countRdvByMedecinAndDate(Long idMedecin, LocalDate date);
    List<RDV> getRdvToday() ;
}
