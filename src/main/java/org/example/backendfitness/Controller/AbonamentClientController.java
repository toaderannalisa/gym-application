package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.AbonamentClientBLL;
import org.example.backendfitness.DataLayer.AbonamentClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/abonamente-clienti")
@CrossOrigin(origins = "*")
public class AbonamentClientController {

    private final AbonamentClientBLL abonamentClientBLL = new AbonamentClientBLL();

    @GetMapping
    public ResponseEntity<List<AbonamentClient>> getAllAbonamenteClienti() {
        try {
            List<AbonamentClient> abonamente = abonamentClientBLL.getAllAbonamenteClienti();
            return ResponseEntity.ok(abonamente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<AbonamentClient> getAbonamentClientById(@PathVariable int id) {
        try {
            AbonamentClient abonament = abonamentClientBLL.getAbonamentClientById(id);
            if (abonament != null) {
                return ResponseEntity.ok(abonament);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AbonamentClient>> getAbonamenteByUserId(@PathVariable int userId) {
        try {
            List<AbonamentClient> abonamente = abonamentClientBLL.getAbonamenteByUserId(userId);
            return ResponseEntity.ok(abonamente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<AbonamentClient>> getActiveAbonamenteByUserId(@PathVariable int userId) {
        try {
            List<AbonamentClient> abonamente = abonamentClientBLL.getActiveAbonamenteByUserId(userId);
            return ResponseEntity.ok(abonamente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}/current")
    public ResponseEntity<AbonamentClient> getCurrentActiveAbonament(@PathVariable int userId) {
        try {
            AbonamentClient abonament = abonamentClientBLL.getCurrentActiveAbonament(userId);
            if (abonament != null) {
                return ResponseEntity.ok(abonament);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}/has-valid")
    public ResponseEntity<Boolean> hasValidAbonament(@PathVariable int userId) {
        try {
            boolean hasValid = abonamentClientBLL.hasValidAbonament(userId);
            return ResponseEntity.ok(hasValid);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/expiring/{days}")
    public ResponseEntity<List<AbonamentClient>> getExpiringAbonamente(@PathVariable int days) {
        try {
            List<AbonamentClient> abonamente = abonamentClientBLL.getExpiringAbonamente(days);
            return ResponseEntity.ok(abonamente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addAbonamentClient(@RequestBody AbonamentClient abonament) {
        try {
            AbonamentClient newAbonament = abonamentClientBLL.addAbonamentClient(abonament);
            return ResponseEntity.status(HttpStatus.CREATED).body(newAbonament);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea abonamentului");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAbonamentClient(@PathVariable int id, @RequestBody AbonamentClient abonament) {
        try {
            AbonamentClient updated = abonamentClientBLL.updateAbonamentClient(abonament, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea abonamentului");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAbonamentClient(@PathVariable int id) {
        try {
            boolean deleted = abonamentClientBLL.deleteAbonamentClient(id);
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
    public ResponseEntity<?> toggleActivateAbonament(@PathVariable int id, @RequestParam boolean activ) {
        try {
            boolean updated = abonamentClientBLL.activateDeactivateAbonament(id, activ);
            if (updated) {
                String message = activ ? "Abonament activat cu succes" : "Abonament dezactivat cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }

    @PatchMapping("/{id}/extend")
    public ResponseEntity<?> extendAbonament(@PathVariable int id, @RequestParam int extraDays) {
        try {
            boolean extended = abonamentClientBLL.extendAbonament(id, extraDays);
            if (extended) {
                return ResponseEntity.ok("Abonament prelungit cu " + extraDays + " zile");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la prelungirea abonamentului");
        }
    }
}