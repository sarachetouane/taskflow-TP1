package ma.service;

import ma.entities.classes.Antecedent;
import ma.repository.AntecedentRepository;

import java.util.List;

public class AntecedentService {
    private AntecedentRepository repository = new AntecedentRepository();

    public List<Antecedent> getAllAntecedents() {
        return repository.findAll();
    }

    public boolean addAntecedent(Antecedent a) {
        return repository.save(a);
    }

    public boolean updateAntecedent(Antecedent a) {
        return repository.update(a);
    }

    public boolean deleteAntecedent(Long id) {
        return repository.delete(id);
    }
}
