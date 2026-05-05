package casacultura.controllers;

import casacultura.models.Spectacol;
import casacultura.services.SpectacolService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/spectacole")
public class SpectacolController {

    private final SpectacolService spectacolService;

    public SpectacolController(SpectacolService spectacolService) {
        this.spectacolService = spectacolService;
    }

    @GetMapping
    public List<Spectacol> getAll() {
        return spectacolService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable int id) {
        Spectacol s = spectacolService.getById(id);
        if (s == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(s);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestParam int salaId, @RequestBody Spectacol spectacol) {
        Spectacol creat = spectacolService.create(salaId, spectacol);
        if (creat == null) return ResponseEntity.badRequest().body("salaId invalid");
        return ResponseEntity.ok(creat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestParam int salaId, @RequestBody Spectacol spectacol) {
        Spectacol upd = spectacolService.update(id, salaId, spectacol);
        if (upd == null) return ResponseEntity.badRequest().body("id sau salaId invalid");
        return ResponseEntity.ok(upd);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        boolean ok = spectacolService.delete(id);
        if (!ok) return ResponseEntity.notFound().build();
        return ResponseEntity.ok("sters");
    }
}
