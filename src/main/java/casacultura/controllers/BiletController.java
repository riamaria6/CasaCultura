package casacultura.controllers;

import casacultura.models.Bilet;
import casacultura.services.BiletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bilete")
public class BiletController {

    private final BiletService biletService;

    public BiletController(BiletService biletService) {
        this.biletService = biletService;
    }

    @PostMapping
    public ResponseEntity<?> cumpara(@RequestParam int spectacolId,
                                     @RequestParam String nume,
                                     @RequestParam double pret) {
        Bilet b = biletService.cumparaBilet(spectacolId, nume, pret);
        return ResponseEntity.ok(b);
    }

}
