package casacultura.services;

import casacultura.models.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BiletServiceTest {

    @Test
    void cumparare_bilet_scade_locurile() {
        // atentie: constructorii sunt cei reali din clasele tale (java), fara "id: ..." etc.

        // daca la tine Sala are tipul ca String, folosim .name()
        Sala sala = new Sala(1, "Sala Mare", 2, false, SalaType.SALA_MARE.name());

        Spectacol spectacol = new Spectacol(1, "Test", sala, "2026-01-01 10:00");

        SpectacolService spectacolService = new SpectacolServiceFake(spectacol);
        BiletService biletService = new BiletService(spectacolService);

        biletService.cumparaBilet(1, "Maria", 50.0);

        assertEquals(1, spectacol.getLocuriDisponibile());
    }

    @Test
    void cumparare_bilet_fara_locuri_arunca_eroare() {
        Sala sala = new Sala(1, "Sala Mare", 1, false, SalaType.SALA_MARE.name());
        Spectacol spectacol = new Spectacol(1, "Test", sala, "2026-01-01 10:00");

        SpectacolService spectacolService = new SpectacolServiceFake(spectacol);
        BiletService biletService = new BiletService(spectacolService);

        // cumparam singurul loc
        biletService.cumparaBilet(1, "Maria", 50.0);

        // acum nu mai sunt locuri -> trebuie sa arunce exceptie
        assertThrows(Exception.class, () -> biletService.cumparaBilet(1, "Ana", 50.0));
    }
}
