package casacultura.models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserPermissionsTest {
// se testeaza metoda areAccesLaSala

    @Test
    void regizor_are_acces_la_sala_mare() {
        User user = new User(1, "Ana", Role.REGIZOR);
        Sala sala = new Sala(1, "Sala Mare", 200, false, SalaType.SALA_MARE);

        assertTrue(user.areAccesLaSala(sala));
    }

    @Test
    void spectator_nu_are_acces() {
        User user = new User(2, "Ion", Role.SPECTATOR);
        Sala sala = new Sala(2, "Sala Mica", 120, false, SalaType.SALA_MICA);

        assertFalse(user.areAccesLaSala(sala));
    }

    @Test
    void profesor_muzica_are_acces_la_repetitie_muzica() {
        User user = new User(3, "Mihai", Role.PROFESOR_MUZICA);
        Sala sala = new Sala(3, "Repetitii Muzica", 40, false, SalaType.SALA_REPETITIE_MUZICA);

        assertTrue(user.areAccesLaSala(sala));
    }
}
