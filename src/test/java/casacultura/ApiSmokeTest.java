package casacultura;

import org.junit.jupiter.api.Test;

import java.net.HttpURLConnection;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApiSmokeTest {

    @Test
    void api_spectacole_raspunde_200() throws Exception {

        // adresa endpoint
        URL url = new URL("http://localhost:8080/api/spectacole");

        // deschidem conexiunea HTTP
        HttpURLConnection connection =
                (HttpURLConnection) url.openConnection();

        // setam metoda GET
        connection.setRequestMethod("GET");

        // luam statusul HTTP
        int status = connection.getResponseCode();

        // verificam ca API-ul raspunde OK
        assertEquals(200, status);
    }
}
