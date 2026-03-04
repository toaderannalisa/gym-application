package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.ClasaFitnessBLL;
import org.example.backendfitness.DataLayer.ClasaFitness;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clase-fitness")
@CrossOrigin(origins = "*")
public class ClasaFitnessController {

    private final ClasaFitnessBLL clasaFitnessBLL = new ClasaFitnessBLL();

    @GetMapping
    public ResponseEntity<List<ClasaFitness>> getAllClaseFitness() {
        try {
            List<ClasaFitness> clase = clasaFitnessBLL.getAllClaseFitness();
            return ResponseEntity.ok(clase);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/active")
    public ResponseEntity<List<ClasaFitness>> getActiveClaseFitness() {
        try {
            List<ClasaFitness> clase = clasaFitnessBLL.getActiveClaseFitness();
            return ResponseEntity.ok(clase);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/zi/{zi}")
    public ResponseEntity<List<ClasaFitness>> getClaseFitnessByZi(@PathVariable String zi) {
        try {
            List<ClasaFitness> clase = clasaFitnessBLL.getClaseFitnessByZi(zi);
            return ResponseEntity.ok(clase);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/antrenor/{antrenorId}")
    public ResponseEntity<List<ClasaFitness>> getClaseFitnessByAntrenor(@PathVariable int antrenorId) {
        try {
            List<ClasaFitness> clase = clasaFitnessBLL.getClaseFitnessByAntrenor(antrenorId);
            return ResponseEntity.ok(clase);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClasaFitness> getClasaFitnessById(@PathVariable int id) {
        try {
            ClasaFitness clasa = clasaFitnessBLL.getClasaFitnessById(id);
            if (clasa != null) {
                return ResponseEntity.ok(clasa);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addClasaFitness(@RequestBody ClasaFitness clasa) {
        try {
            ClasaFitness newClasa = clasaFitnessBLL.addClasaFitness(clasa);
            return ResponseEntity.status(HttpStatus.CREATED).body(newClasa);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea clasei de fitness");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateClasaFitness(@PathVariable int id, @RequestBody ClasaFitness clasa) {
        try {
            ClasaFitness updated = clasaFitnessBLL.updateClasaFitness(clasa, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea clasei de fitness");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClasaFitness(@PathVariable int id) {
        try {
            boolean deleted = clasaFitnessBLL.deleteClasaFitness(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PatchMapping("/{id}/activa")
    public ResponseEntity<?> toggleActivateClasaFitness(@PathVariable int id, @RequestParam boolean activa) {
        try {
            boolean updated = clasaFitnessBLL.activateDeactivateClasaFitness(id, activa);
            if (updated) {
                String message = activa ? "Clasa de fitness activată cu succes" : "Clasa de fitness dezactivată cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }
}