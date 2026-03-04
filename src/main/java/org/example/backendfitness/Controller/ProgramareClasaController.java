package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.ProgramareClasaBLL;
import org.example.backendfitness.DataLayer.ProgramareClasa;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/programari-clase")
@CrossOrigin(origins = "*")
public class ProgramareClasaController {

    private final ProgramareClasaBLL programareClasaBLL = new ProgramareClasaBLL();

    @GetMapping
    public ResponseEntity<List<ProgramareClasa>> getAllProgramariClase() {
        try {
            List<ProgramareClasa> programari = programareClasaBLL.getAllProgramariClase();
            return ResponseEntity.ok(programari);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgramareClasa> getProgramareClasaById(@PathVariable int id) {
        try {
            ProgramareClasa programare = programareClasaBLL.getProgramareClasaById(id);
            if (programare != null) {
                return ResponseEntity.ok(programare);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProgramareClasa>> getProgramariByUserId(@PathVariable int userId) {
        try {
            List<ProgramareClasa> programari = programareClasaBLL.getProgramariByUserId(userId);
            return ResponseEntity.ok(programari);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}/date/{date}")
    public ResponseEntity<List<ProgramareClasa>> getProgramariByUserAndDate(
            @PathVariable int userId,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        try {
            List<ProgramareClasa> programari = programareClasaBLL.getProgramariByUserAndDate(userId, date);
            return ResponseEntity.ok(programari);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clasa/{clasaId}")
    public ResponseEntity<List<ProgramareClasa>> getProgramariByClasaId(@PathVariable int clasaId) {
        try {
            List<ProgramareClasa> programari = programareClasaBLL.getProgramariByClasaId(clasaId);
            return ResponseEntity.ok(programari);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clasa/{clasaId}/date/{date}/confirmed")
    public ResponseEntity<List<ProgramareClasa>> getProgramariConfirmateForClasaAndDate(
            @PathVariable int clasaId,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        try {
            List<ProgramareClasa> programari = programareClasaBLL.getProgramariConfirmateForClasaAndDate(clasaId, date);
            return ResponseEntity.ok(programari);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/clasa/{clasaId}/date/{date}/available-spots")
    public ResponseEntity<Integer> getAvailableSpots(
            @PathVariable int clasaId,
            @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") Date date) {
        try {
            int availableSpots = programareClasaBLL.getAvailableSpots(clasaId, date);
            return ResponseEntity.ok(availableSpots);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addProgramareClasa(@RequestBody ProgramareClasa programare) {
        try {
            ProgramareClasa newProgramare = programareClasaBLL.addProgramareClasa(programare);
            return ResponseEntity.status(HttpStatus.CREATED).body(newProgramare);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea programării");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProgramareClasa(@PathVariable int id, @RequestBody ProgramareClasa programare) {
        try {
            ProgramareClasa updated = programareClasaBLL.updateProgramareClasa(programare, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea programării");
        }
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<?> cancelProgramare(@PathVariable int id) {
        try {
            boolean canceled = programareClasaBLL.cancelProgramare(id);
            if (canceled) {
                return ResponseEntity.ok("Programare anulată cu succes");
            } else {
                return ResponseEntity.badRequest().body("Nu se poate anula programarea");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la anularea programării");
        }
    }

    @PatchMapping("/{id}/finalize")
    public ResponseEntity<?> finalizeProgramare(@PathVariable int id) {
        try {
            boolean finalized = programareClasaBLL.finalizeProgramare(id);
            if (finalized) {
                return ResponseEntity.ok("Programare finalizată cu succes");
            } else {
                return ResponseEntity.badRequest().body("Nu se poate finaliza programarea");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la finalizarea programării");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProgramareClasa(@PathVariable int id) {
        try {
            boolean deleted = programareClasaBLL.deleteProgramareClasa(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}