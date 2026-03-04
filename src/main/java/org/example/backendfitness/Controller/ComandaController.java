package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.ComandaBLL;
import org.example.backendfitness.DataLayer.Comanda;
import org.example.backendfitness.DataLayer.DetaliiComanda;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comenzi")
@CrossOrigin(origins = "*")
public class ComandaController {

    private final ComandaBLL comandaBLL = new ComandaBLL();

    // ===== COMENZI =====
    @GetMapping
    public ResponseEntity<List<Comanda>> getAllComenzi() {
        try {
            List<Comanda> comenzi = comandaBLL.getAllComenzi();
            return ResponseEntity.ok(comenzi);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Comanda> getComandaById(@PathVariable int id) {
        try {
            Comanda comanda = comandaBLL.getComandaById(id);
            if (comanda != null) {
                return ResponseEntity.ok(comanda);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Comanda>> getComenziByUserId(@PathVariable int userId) {
        try {
            List<Comanda> comenzi = comandaBLL.getComenziByUserId(userId);
            return ResponseEntity.ok(comenzi);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Comanda>> getComenziByStatus(@PathVariable String status) {
        try {
            List<Comanda> comenzi = comandaBLL.getComenziByStatus(status);
            return ResponseEntity.ok(comenzi);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/statusuri")
    public ResponseEntity<List<String>> getAllStatusuri() {
        try {
            List<String> statusuri = comandaBLL.getAllStatusuri();
            return ResponseEntity.ok(statusuri);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/period")
    public ResponseEntity<List<Comanda>> getComenziByDateRange(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            List<Comanda> comenzi = comandaBLL.getComenziByDateRange(startDate, endDate);
            return ResponseEntity.ok(comenzi);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/vanzari/total")
    public ResponseEntity<BigDecimal> getTotalVanzariByPeriod(
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate) {
        try {
            BigDecimal total = comandaBLL.getTotalVanzariByPeriod(startDate, endDate);
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addComanda(@RequestBody Comanda comanda) {
        try {
            Comanda newComanda = comandaBLL.addComanda(comanda);
            return ResponseEntity.status(HttpStatus.CREATED).body(newComanda);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea comenzii");
        }
    }

    @PostMapping("/complete")
    public ResponseEntity<?> createComandaWithDetails(@RequestBody Map<String, Object> requestData) {
        try {
            System.out.println("Received request data: " + requestData);

            // Extract comanda and detalii from request
            Map<String, Object> comandaData = (Map<String, Object>) requestData.get("comanda");
            List<Map<String, Object>> detaliiData = (List<Map<String, Object>>) requestData.get("detalii");

            if (comandaData == null || detaliiData == null || detaliiData.isEmpty()) {
                return ResponseEntity.badRequest().body("Date incomplete pentru comandă");
            }

            // Create Comanda object with all required fields
            Comanda comanda = new Comanda();
            comanda.setUser_id((Integer) comandaData.get("user_id"));
            comanda.setObservatii((String) comandaData.get("observatii"));
            comanda.setData_comanda(new Date()); // Set current date
            comanda.setStatus("plasata"); // Set initial status

            // Handle data_ridicare if provided
            if (comandaData.get("data_ridicare") != null) {
                // If date is provided as string, parse it
                // For now, set to null as it's usually set later
                comanda.setData_ridicare(null);
            } else {
                comanda.setData_ridicare(null);
            }

            // Create DetaliiComanda objects and calculate total
            List<DetaliiComanda> detaliiList = new java.util.ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;

            for (Map<String, Object> detaliuData : detaliiData) {
                DetaliiComanda detaliu = new DetaliiComanda();
                detaliu.setProdus_id((Integer) detaliuData.get("produs_id"));
                detaliu.setCantitate((Integer) detaliuData.get("cantitate"));

                // Handle price conversion properly
                BigDecimal pretUnitar;
                Object pretObj = detaliuData.get("pret_unitar");
                if (pretObj instanceof Double) {
                    pretUnitar = BigDecimal.valueOf((Double) pretObj);
                } else if (pretObj instanceof Integer) {
                    pretUnitar = BigDecimal.valueOf((Integer) pretObj);
                } else {
                    pretUnitar = new BigDecimal(pretObj.toString());
                }
                detaliu.setPret_unitar(pretUnitar);

                // Calculate subtotal for this item
                BigDecimal subtotal = pretUnitar.multiply(BigDecimal.valueOf(detaliu.getCantitate()));

                // Add to total
                total = total.add(subtotal);

                detaliiList.add(detaliu);
            }

            // Set the calculated total
            comanda.setTotal(total);

            System.out.println("Creating comanda with total: " + total);
            System.out.println("Comanda details: " + comanda);

            Comanda newComanda = comandaBLL.createComandaWithDetails(comanda, detaliiList);
            return ResponseEntity.status(HttpStatus.CREATED).body(newComanda);

        } catch (ClassCastException e) {
            System.err.println("Type conversion error: " + e.getMessage());
            return ResponseEntity.badRequest().body("Formatarea datelor este incorectă");
        } catch (IllegalArgumentException e) {
            System.err.println("Validation error: " + e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea comenzii complete: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateComanda(@PathVariable int id, @RequestBody Comanda comanda) {
        try {
            Comanda updated = comandaBLL.updateComanda(comanda, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea comenzii");
        }
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateComandaStatus(@PathVariable int id, @RequestParam String status) {
        try {
            boolean updated = comandaBLL.updateComandaStatus(id, status);
            if (updated) {
                return ResponseEntity.ok("Status actualizat cu succes");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComanda(@PathVariable int id) {
        try {
            boolean deleted = comandaBLL.deleteComanda(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // ===== DETALII COMENZI =====
    @GetMapping("/detalii")
    public ResponseEntity<List<DetaliiComanda>> getAllDetaliiComanda() {
        try {
            List<DetaliiComanda> detalii = comandaBLL.getAllDetaliiComanda();
            return ResponseEntity.ok(detalii);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/detalii/{id}")
    public ResponseEntity<DetaliiComanda> getDetaliiComandaById(@PathVariable int id) {
        try {
            DetaliiComanda detalii = comandaBLL.getDetaliiComandaById(id);
            if (detalii != null) {
                return ResponseEntity.ok(detalii);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{comandaId}/detalii")
    public ResponseEntity<List<DetaliiComanda>> getDetaliiByComandaId(@PathVariable int comandaId) {
        try {
            List<DetaliiComanda> detalii = comandaBLL.getDetaliiByComandaId(comandaId);
            return ResponseEntity.ok(detalii);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/detalii")
    public ResponseEntity<?> addDetaliiComanda(@RequestBody DetaliiComanda detalii) {
        try {
            DetaliiComanda newDetalii = comandaBLL.addDetaliiComanda(detalii);
            return ResponseEntity.status(HttpStatus.CREATED).body(newDetalii);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la adăugarea detaliilor comenzii");
        }
    }

    @DeleteMapping("/detalii/{id}")
    public ResponseEntity<Void> deleteDetaliiComanda(@PathVariable int id) {
        try {
            boolean deleted = comandaBLL.deleteDetaliiComanda(id);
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