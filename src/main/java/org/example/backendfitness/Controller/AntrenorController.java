package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.AntrenorBLL;
import org.example.backendfitness.DataLayer.Antrenor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/antrenori")
@CrossOrigin(origins = "*")
public class AntrenorController {

    private final AntrenorBLL antrenorBLL = new AntrenorBLL();

    @GetMapping
    public ResponseEntity<List<Antrenor>> getAllAntrenori() {
        try {
            List<Antrenor> antrenori = antrenorBLL.getAllAntrenori();
            return ResponseEntity.ok(antrenori);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/activi")
    public ResponseEntity<List<Antrenor>> getActiveAntrenori() {
        try {
            List<Antrenor> antrenori = antrenorBLL.getActiveAntrenori();
            return ResponseEntity.ok(antrenori);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Antrenor> getAntrenorById(@PathVariable int id) {
        try {
            Antrenor antrenor = antrenorBLL.getAntrenorById(id);
            if (antrenor != null) {
                return ResponseEntity.ok(antrenor);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addAntrenor(@RequestBody Antrenor antrenor) {
        try {
            Antrenor newAntrenor = antrenorBLL.addAntrenor(antrenor);
            return ResponseEntity.status(HttpStatus.CREATED).body(newAntrenor);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea antrenorului");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAntrenor(@PathVariable int id, @RequestBody Antrenor antrenor) {
        try {
            Antrenor updated = antrenorBLL.updateAntrenor(antrenor, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea antrenorului");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAntrenor(@PathVariable int id) {
        try {
            boolean deleted = antrenorBLL.deleteAntrenor(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PatchMapping("/{id}/activ")
    public ResponseEntity<?> toggleActivateAntrenor(@PathVariable int id, @RequestParam boolean activ) {
        try {
            boolean updated = antrenorBLL.activateDeactivateAntrenor(id, activ);
            if (updated) {
                String message = activ ? "Antrenor activat cu succes" : "Antrenor dezactivat cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }
}