package casacultura.services;

import casacultura.models.Bilet;
import casacultura.models.Spectacol;
import casacultura.repositories.BiletRepository;
import casacultura.repositories.SpectacolRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BiletService {

    private final BiletRepository biletRepository;
    private final SpectacolRepository spectacolRepository;

    public BiletService(BiletRepository biletRepository, SpectacolRepository spectacolRepository) {
        this.biletRepository = biletRepository;
        this.spectacolRepository = spectacolRepository;
    }

    @Transactional
    public Bilet cumparaBilet(int spectacolId, String numeSpectator, double pret) {

        Spectacol spectacol = spectacolRepository.findById(spectacolId)
                .orElseThrow(() -> new RuntimeException("spectacol inexistent"));

        if (spectacol.getLocuriDisponibile() <= 0) {
            throw new RuntimeException("nu mai sunt locuri disponibile");
        }

        // scadem locurile
        spectacol.setLocuriDisponibile(spectacol.getLocuriDisponibile() - 1);
        spectacolRepository.save(spectacol);

        // salvam biletul
        Bilet bilet = new Bilet();
        bilet.setSpectacol(spectacol);
        bilet.setNumeSpectator(numeSpectator);
        bilet.setPret(pret);

        return biletRepository.save(bilet);
    }


}
