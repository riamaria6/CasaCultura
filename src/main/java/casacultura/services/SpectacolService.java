package casacultura.services;

import casacultura.models.Sala;
import casacultura.models.Spectacol;
import casacultura.repositories.SalaRepository;
import casacultura.repositories.SpectacolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpectacolService {

    private final SpectacolRepository spectacolRepository;
    private final SalaRepository salaRepository;

    public SpectacolService(SpectacolRepository spectacolRepository, SalaRepository salaRepository) {
        this.spectacolRepository = spectacolRepository;
        this.salaRepository = salaRepository;
    }

    public List<Spectacol> getAll() {
        return spectacolRepository.findAll();
    }

    public Spectacol getById(int id) {
        return spectacolRepository.findById(id).orElse(null);
    }

    public Spectacol create(int salaId, Spectacol spectacol) {
        Sala sala = salaRepository.findById(salaId).orElse(null);
        if (sala == null) return null;

        spectacol.setSala(sala);

        // daca nu e setat, il punem pe capacitatea salii
        if (spectacol.getLocuriDisponibile() <= 0) {
            spectacol.setLocuriDisponibile(sala.getLocuri());
        }

        return spectacolRepository.save(spectacol);
    }

    public Spectacol update(int id, int salaId, Spectacol nou) {
        Spectacol existent = getById(id);
        if (existent == null) return null;

        Sala sala = salaRepository.findById(salaId).orElse(null);
        if (sala == null) return null;

        existent.setTitlu(nou.getTitlu());
        existent.setSala(sala);
        existent.setDataOra(nou.getDataOra());
        existent.setLocuriDisponibile(nou.getLocuriDisponibile());

        return spectacolRepository.save(existent);
    }

    public boolean delete(int id) {
        if (!spectacolRepository.existsById(id)) return false;
        spectacolRepository.deleteById(id);
        return true;
    }

    // folosit la cumparare bilet
    public boolean scadeLoc(int spectacolId) {
        Spectacol s = getById(spectacolId);
        if (s == null) return false;
        if (s.getLocuriDisponibile() <= 0) return false;

        s.setLocuriDisponibile(s.getLocuriDisponibile() - 1);
        spectacolRepository.save(s);
        return true;
    }
}
