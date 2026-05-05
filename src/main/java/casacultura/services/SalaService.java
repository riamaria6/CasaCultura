package casacultura.services;

import casacultura.models.Sala;
import casacultura.repositories.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository salaRepository;

    public SalaService(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    public List<Sala> getAll() {
        return salaRepository.findAll();
    }

    public Sala getById(int id) {
        return salaRepository.findById(id).orElse(null);
    }

    public Sala create(Sala sala) {
        return salaRepository.save(sala);
    }
}
