package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.ProdusBLL;
import org.example.backendfitness.DataLayer.Produs;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produse")
@CrossOrigin(origins = "*")
public class ProdusController {

    private final ProdusBLL produsBLL = new ProdusBLL();

    @GetMapping
    public ResponseEntity<List<Produs>> getAllProduse() {
        try {
            List<Produs> produse = produsBLL.getAllProduse();
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/active")
    public ResponseEntity<List<Produs>> getActiveProduse() {
        try {
            List<Produs> produse = produsBLL.getActiveProduse();
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/in-stoc")
    public ResponseEntity<List<Produs>> getProduseInStoc() {
        try {
            List<Produs> produse = produsBLL.getProduseInStoc();
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Produs>> getProduseByCategorie(@PathVariable String categorie) {
        try {
            List<Produs> produse = produsBLL.getProduseByCategorie(categorie);
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/categorie/{categorie}/in-stoc")
    public ResponseEntity<List<Produs>> getProduseByCategorieSiStoc(@PathVariable String categorie) {
        try {
            List<Produs> produse = produsBLL.getProduseByCategorieSiStoc(categorie);
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/low-stock/{threshold}")
    public ResponseEntity<List<Produs>> getProduseWithLowStock(@PathVariable int threshold) {
        try {
            List<Produs> produse = produsBLL.getProduseWithLowStock(threshold);
            return ResponseEntity.ok(produse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/categorii")
    public ResponseEntity<List<String>> getAllCategorii() {
        try {
            List<String> categorii = produsBLL.getAllCategorii();
            return ResponseEntity.ok(categorii);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produs> getProdusById(@PathVariable int id) {
        try {
            Produs produs = produsBLL.getProdusById(id);
            if (produs != null) {
                return ResponseEntity.ok(produs);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}/available/{cantitate}")
    public ResponseEntity<Boolean> isAvailable(@PathVariable int id, @PathVariable int cantitate) {
        try {
            boolean available = produsBLL.isAvailable(id, cantitate);
            return ResponseEntity.ok(available);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addProdus(@RequestBody Produs produs) {
        try {
            Produs newProdus = produsBLL.addProdus(produs);
            return ResponseEntity.status(HttpStatus.CREATED).body(newProdus);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea produsului");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProdus(@PathVariable int id, @RequestBody Produs produs) {
        try {
            Produs updated = produsBLL.updateProdus(produs, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea produsului");
        }
    }

    @PatchMapping("/{id}/stoc")
    public ResponseEntity<?> updateStoc(@PathVariable int id, @RequestParam int newStoc) {
        try {
            boolean updated = produsBLL.updateStoc(id, newStoc);
            if (updated) {
                return ResponseEntity.ok("Stoc actualizat cu succes");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea stocului");
        }
    }

    @PatchMapping("/{id}/stoc/increase")
    public ResponseEntity<?> increaseStoc(@PathVariable int id, @RequestParam int cantitate) {
        try {
            boolean updated = produsBLL.increaseStoc(id, cantitate);
            if (updated) {
                return ResponseEntity.ok("Stoc mărit cu " + cantitate + " unități");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la mărirea stocului");
        }
    }

    @PatchMapping("/{id}/stoc/decrease")
    public ResponseEntity<?> decreaseStoc(@PathVariable int id, @RequestParam int cantitate) {
        try {
            boolean updated = produsBLL.decreaseStoc(id, cantitate);
            if (updated) {
                return ResponseEntity.ok("Stoc scăzut cu " + cantitate + " unități");
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la scăderea stocului");
        }
    }

    @PatchMapping("/{id}/activ")
    public ResponseEntity<?> toggleActivateProdus(@PathVariable int id, @RequestParam boolean activ) {
        try {
            boolean updated = produsBLL.activateDeactivateProdus(id, activ);
            if (updated) {
                String message = activ ? "Produs activat cu succes" : "Produs dezactivat cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProdus(@PathVariable int id) {
        try {
            boolean deleted = produsBLL.deleteProdus(id);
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