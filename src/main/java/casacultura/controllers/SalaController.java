package casacultura.controllers;

import casacultura.models.Sala;
import casacultura.services.SalaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sali")
public class SalaController {

    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @GetMapping
    public List<Sala> getAll() {
        return salaService.getAll();
    }
}
