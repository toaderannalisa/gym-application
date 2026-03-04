package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.PlataBLL;
import org.example.backendfitness.DataLayer.Plata;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/plati")
@CrossOrigin(origins = "*")
public class PlataController {

    private final PlataBLL plataBLL = new PlataBLL();

    @GetMapping
    public ResponseEntity<List<Plata>> getAllPlati() {
        try {
            List<Plata> plati = plataBLL.getAllPlati();
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plata> getPlataById(@PathVariable int id) {
        try {
            Plata plata = plataBLL.getPlataById(id);
            if (plata != null) {
                return ResponseEntity.ok(plata);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Plata>> getPlatiByUserId(@PathVariable int userId) {
        try {
            List<Plata> plati = plataBLL.getPlatiByUserId(userId);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/tip/{tipPlata}")
    public ResponseEntity<List<Plata>> getPlatiByTip(@PathVariable String tipPlata) {
        try {
            List<Plata> plati = plataBLL.getPlatiByTip(tipPlata);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Plata>> getPlatiByStatus(@PathVariable String status) {
        try {
            List<Plata> plati = plataBLL.getPlatiByStatus(status);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/metoda/{metodaPlata}")
    public ResponseEntity<List<Plata>> getPlatiByMetoda(@PathVariable String metodaPlata) {
        try {
            List<Plata> plati = plataBLL.getPlatiByMetoda(metodaPlata);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/referinta/{tipPlata}/{referintaId}")
    public ResponseEntity<List<Plata>> getPlatiForReference(
            @PathVariable String tipPlata,
            @PathVariable int referintaId) {
        try {
            List<Plata> plati = plataBLL.getPlatiForReference(tipPlata, referintaId);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/period")
    public ResponseEntity<List<Plata>> getPlatiByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            List<Plata> plati = plataBLL.getPlatiByDateRange(startDate, endDate);
            return ResponseEntity.ok(plati);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalPlatiByPeriod(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            BigDecimal total = plataBLL.getTotalPlatiByPeriod(startDate, endDate);
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/total/tip/{tipPlata}")
    public ResponseEntity<BigDecimal> getTotalPlatiByTip(
            @PathVariable String tipPlata,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            BigDecimal total = plataBLL.getTotalPlatiByTip(tipPlata, startDate, endDate);
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/total/metoda/{metodaPlata}")
    public ResponseEntity<BigDecimal> getTotalPlatiByMetoda(
            @PathVariable String metodaPlata,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            BigDecimal total = plataBLL.getTotalPlatiByMetoda(metodaPlata, startDate, endDate);
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/check-payment/{tipPlata}/{referintaId}")
    public ResponseEntity<Boolean> hasCompletedPaymentForReference(
            @PathVariable String tipPlata,
            @PathVariable int referintaId) {
        try {
            boolean hasPayment = plataBLL.hasCompletedPaymentForReference(tipPlata, referintaId);
            return ResponseEntity.ok(hasPayment);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/tipuri")
    public ResponseEntity<List<String>> getAllTipuriPlata() {
        try {
            List<String> tipuri = plataBLL.getAllTipuriPlata();
            return ResponseEntity.ok(tipuri);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/metode")
    public ResponseEntity<List<String>> getAllMetodePlata() {
        try {
            List<String> metode = plataBLL.getAllMetodePlata();
            return ResponseEntity.ok(metode);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/statusuri")
    public ResponseEntity<List<String>> getAllStatusuriPlata() {
        try {
            List<String> statusuri = plataBLL.getAllStatusuriPlata();
            return ResponseEntity.ok(statusuri);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addPlata(@RequestBody Plata plata) {
        try {
            Plata newPlata = plataBLL.addPlata(plata);
            return ResponseEntity.status(HttpStatus.CREATED).body(newPlata);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea plății");
        }
    }

    @PostMapping("/process")
    public ResponseEntity<?> processPayment(@RequestBody Map<String, Object> paymentData) {
        try {
            int userId = (Integer) paymentData.get("user_id");
            String tipPlata = (String) paymentData.get("tip_plata");
            int referintaId = (Integer) paymentData.get("referinta_id");
            BigDecimal suma = new BigDecimal(paymentData.get("suma").toString());
            String metodaPlata = (String) paymentData.get("metoda_plata");

            Plata newPlata = plataBLL.processPayment(userId, tipPlata, referintaId, suma, metodaPlata);
            return ResponseEntity.status(HttpStatus.CREATED).body(newPlata);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la procesarea plății");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePlata(@PathVariable int id, @RequestBody Plata plata) {
        try {
            Plata updated = plataBLL.updatePlata(plata, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea plății");
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updatePlataStatus(@PathVariable int id, @RequestParam String status) {
        try {
            boolean updated = plataBLL.updatePlataStatus(id, status);
            if (updated) {
                return ResponseEntity.ok("Status plată actualizat cu succes");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului plății");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlata(@PathVariable int id) {
        try {
            boolean deleted = plataBLL.deletePlata(id);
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