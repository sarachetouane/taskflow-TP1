package ma.service;

import ma.entities.classes.Facture;
import ma.mvc.dto.FactureDTO;
import ma.repository.FactureRepository;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

public class FactureService {

    private FactureRepository repository;

    public FactureService() {
        this.repository = new FactureRepository();
    }

    private FactureDTO toDTO(Facture f) {
        return new FactureDTO(
                f.getIdFacture(),
                f.getTotaleFacture(),
                f.getTotalePaye(),
                f.getReste(),
                f.getStatut(),
                f.getDateFacture(),
                f.getIdDM()
        );
    }

    private Facture toEntity(FactureDTO dto) {
        return new Facture(
                dto.getIdFacture(),
                dto.getTotaleFacture(),
                dto.getTotalePaye(),
                dto.getReste(),
                dto.getStatut(),
                dto.getDateFacture(),
                dto.getIdDM()
        );
    }

    public void mettreAJourStatut(FactureDTO dto) {
        if (dto.getReste() > 0) {
            dto.setStatut("NON_PAYE");
        } else {
            dto.setStatut("PAYE");
        }

        if (dto.getDateFacture() != null &&
                ChronoUnit.DAYS.between(dto.getDateFacture(), LocalDateTime.now()) > 30 &&
                dto.getReste() > 0) {
            System.out.println("⚠ Facture impayée depuis plus de 30 jours ! Alerter le service comptable");
        }
    }

    private void mettreAJourStatut(Facture f) {
        if (f.getReste() > 0) {
            f.setStatut("NON_PAYE");
        } else {
            f.setStatut("PAYE");
        }

        if (f.getDateFacture() != null &&
                ChronoUnit.DAYS.between(f.getDateFacture(), LocalDateTime.now()) > 30 &&
                f.getReste() > 0) {
            System.out.println("⚠ Facture impayée depuis plus de 30 jours ! Alerter le service comptable");
        }
    }

    public FactureDTO creerFacture(FactureDTO dto) throws SQLException {
        if (dto == null) throw new IllegalArgumentException("dto null");

        dto.setReste(dto.getTotaleFacture() - dto.getTotalePaye());

        mettreAJourStatut(dto);

        if (dto.getDateFacture() == null) dto.setDateFacture(LocalDateTime.now());

        Facture entity = toEntity(dto);
        repository.save(entity);
        dto.setIdFacture(entity.getIdFacture());
        return dto;
    }

    public FactureDTO modifier(long id, FactureDTO dto) throws SQLException {
        Facture existing = repository.findById(id);
        if (existing == null) throw new RuntimeException("Facture introuvable");

        existing.setTotaleFacture(dto.getTotaleFacture());
        existing.setTotalePaye(dto.getTotalePaye());
        existing.setReste(dto.getTotaleFacture() - dto.getTotalePaye());
        existing.setDateFacture(dto.getDateFacture() != null ? dto.getDateFacture() : existing.getDateFacture());
        existing.setIdDM(dto.getIdDM());


        mettreAJourStatut(existing);

        repository.save(existing);
        return toDTO(existing);
    }

    public FactureDTO payerFacture(long id, double montant) throws SQLException {
        Facture f = repository.findById(id);
        if (f == null) throw new RuntimeException("Facture introuvable");

        f.setTotalePaye(f.getTotalePaye() + montant);
        f.setReste(f.getTotaleFacture() - f.getTotalePaye());


        mettreAJourStatut(f);

        repository.save(f);
        return toDTO(f);
    }

    public void supprimer(long id) throws SQLException {
        repository.deleteById(id);
    }

    public FactureDTO consulter(long id) throws SQLException {
        Facture f = repository.findById(id);
        if (f == null) throw new RuntimeException("Facture introuvable");
        return toDTO(f);
    }

    public List<FactureDTO> consulterTous() throws SQLException {
        List<Facture> list = repository.findAll();
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }
    public FactureDTO ajouter(FactureDTO dto) {
        try {
            return creerFacture(dto);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
