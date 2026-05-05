package casacultura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punctul de pornire al aplicatiei Spring Boot
 * Porneste serverul web si incarca toate componentele
 */

@SpringBootApplication
public class CasaCulturaApplication {

    public static void main(String[] args) {
        SpringApplication.run(CasaCulturaApplication.class, args);
    }

}
