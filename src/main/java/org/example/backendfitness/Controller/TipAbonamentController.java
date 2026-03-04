package org.example.backendfitness.Controller;


import org.example.backendfitness.BuisnessLogicLayer.TipAbonamentBLL;
import org.example.backendfitness.DataLayer.TipAbonament;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipuri-abonamente")
@CrossOrigin(origins = "*")
public class TipAbonamentController {

    private final TipAbonamentBLL tipAbonamentBLL = new TipAbonamentBLL();

    @GetMapping
    public ResponseEntity<List<TipAbonament>> getAllTipuriAbonamente() {
        try {
            List<TipAbonament> tipuri = tipAbonamentBLL.getAllTipuriAbonamente();
            return ResponseEntity.ok(tipuri);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/active")
    public ResponseEntity<List<TipAbonament>> getActiveTipuriAbonamente() {
        try {
            List<TipAbonament> tipuri = tipAbonamentBLL.getActiveTipuriAbonamente();
            return ResponseEntity.ok(tipuri);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipAbonament> getTipAbonamentById(@PathVariable int id) {
        try {
            TipAbonament tipAbonament = tipAbonamentBLL.getTipAbonamentById(id);
            if (tipAbonament != null) {
                return ResponseEntity.ok(tipAbonament);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addTipAbonament(@RequestBody TipAbonament tipAbonament) {
        try {
            TipAbonament newTipAbonament = tipAbonamentBLL.addTipAbonament(tipAbonament);
            return ResponseEntity.status(HttpStatus.CREATED).body(newTipAbonament);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea tipului de abonament");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateTipAbonament(@PathVariable int id, @RequestBody TipAbonament tipAbonament) {
        try {
            TipAbonament updated = tipAbonamentBLL.updateTipAbonament(tipAbonament, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea tipului de abonament");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTipAbonament(@PathVariable int id) {
        try {
            boolean deleted = tipAbonamentBLL.deleteTipAbonament(id);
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
    public ResponseEntity<?> toggleActivateTipAbonament(@PathVariable int id, @RequestParam boolean activ) {
        try {
            boolean updated = tipAbonamentBLL.activateDeactivateTipAbonament(id, activ);
            if (updated) {
                String message = activ ? "Tip abonament activat cu succes" : "Tip abonament dezactivat cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }
}
