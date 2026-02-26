package ma.dentalTech.service.modules.dossierMedicale.impl;

import ma.dentalTech.entities.dossierMedical.SituationFinanciere;
import ma.dentalTech.service.modules.dossierMedicale.api.SituationFinanciereService;

import java.util.ArrayList;
import java.util.List;

public class SituationFinanciereServiceImpl implements SituationFinanciereService {

    private static final List<SituationFinanciere> situations = new ArrayList<>();
    private static Long counter = 1L;

    @Override
    public List<SituationFinanciere> getAllSituations() {
        return situations;
    }

    @Override
    public SituationFinanciere getSituationById(Long id) {
        return situations.stream()
                .filter(s -> s.getId() != null && s.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void createSituation(SituationFinanciere situation) {
        situation.setId(counter++);
        situations.add(situation);
    }

    @Override
    public void updateSituation(SituationFinanciere situation) {
        for (int i = 0; i < situations.size(); i++) {
            if (situations.get(i).getId().equals(situation.getId())) {
                situations.set(i, situation);
                return;
            }
        }
    }

    @Override
    public void deleteSituation(Long id) {
        situations.removeIf(s -> s.getId().equals(id));
    }

    @Override
    public SituationFinanciere getSituationByDossierMedical(Long dossierMedicalId) {
        return situations.stream()
                .filter(s ->
                        s.getDossierMedical() != null &&
                                s.getDossierMedical().getId() != null &&
                                s.getDossierMedical().getId().equals(dossierMedicalId)
                )
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<SituationFinanciere> getSituationsByStatut(String statut) {
        List<SituationFinanciere> result = new ArrayList<>();
        for (SituationFinanciere s : situations) {
            if (s.getStatut() != null && s.getStatut().equalsIgnoreCase(statut)) {
                result.add(s);
            }
        }
        return result;
    }

    @Override
    public void updateMontants(Long id, Double totalActes, Double totalPaye, Double credit) {
        SituationFinanciere s = getSituationById(id);
        if (s != null) {
            s.setTotalDesActes(totalActes);
            s.setTotalPaye(totalPaye);
            s.setReste(credit);
        }
    }
}
