package org.example.backendfitness.Controller;

import org.example.backendfitness.BuisnessLogicLayer.UtilizatorBLL;
import org.example.backendfitness.DataLayer.Utilizator;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/utilizatori")
@CrossOrigin(origins = "*")
public class UtilizatorController {

    private final UtilizatorBLL utilizatorBLL = new UtilizatorBLL();

    @GetMapping
    public ResponseEntity<List<Utilizator>> getAllUtilizatori() {
        try {
            List<Utilizator> utilizatori = utilizatorBLL.getAllUtilizatori();
            return ResponseEntity.ok(utilizatori);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Utilizator> getUtilizatorById(@PathVariable int id) {
        try {
            Utilizator utilizator = utilizatorBLL.getUtilizatorById(id);
            if (utilizator != null) {
                return ResponseEntity.ok(utilizator);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping
    public ResponseEntity<?> addUtilizator(@RequestBody Utilizator utilizator) {
        try {
            Utilizator newUtilizator = utilizatorBLL.addUtilizator(utilizator);
            return ResponseEntity.status(HttpStatus.CREATED).body(newUtilizator);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la crearea utilizatorului");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUtilizator(@PathVariable int id, @RequestBody Utilizator utilizator) {
        try {
            Utilizator updated = utilizatorBLL.updateUtilizator(utilizator, id);
            if (updated != null) {
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea utilizatorului");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUtilizator(@PathVariable int id) {
        try {
            boolean deleted = utilizatorBLL.deleteUtilizator(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/fara-parole")
    public ResponseEntity<List<Utilizator>> getAllUtilizatoriNoPassword() {
        try {
            List<Utilizator> utilizatori = utilizatorBLL.getAllUtilizatoriWithoutPassword();
            return ResponseEntity.ok(utilizatori);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/autentificare")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String parola) {
        try {
            Utilizator user = utilizatorBLL.authenticateUser(username, parola);
            if (user != null) {
                // Nu returnăm parola în răspuns
                user.setParola("");
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Autentificare eșuată");
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la autentificare");
        }
    }

    @PatchMapping("/{id}/activ")
    public ResponseEntity<?> toggleActivateUser(@PathVariable int id, @RequestParam boolean activ) {
        try {
            boolean updated = utilizatorBLL.activateDeactivateUser(id, activ);
            if (updated) {
                String message = activ ? "Utilizator activat cu succes" : "Utilizator dezactivat cu succes";
                return ResponseEntity.ok(message);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la actualizarea statusului");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Utilizator utilizator) {
        try {
            // Setează rolul implicit ca 'user' pentru înregistrări noi
            if (utilizator.getRol() == null || utilizator.getRol().isEmpty()) {
                utilizator.setRol("user");
            }

            Utilizator newUtilizator = utilizatorBLL.addUtilizator(utilizator);
            // Nu returnăm parola în răspuns
            newUtilizator.setParola("");
            return ResponseEntity.status(HttpStatus.CREATED).body(newUtilizator);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la înregistrare");
        }
    }

    @PostMapping("/{id}/reset-password")
    public ResponseEntity<?> resetPassword(@PathVariable int id, @RequestBody Map<String, String> passwordData) {
        try {
            String newPassword = passwordData.get("parola");
            if (newPassword == null || newPassword.trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Parola nouă nu poate fi goală");
            }

            Utilizator user = utilizatorBLL.getUtilizatorById(id);
            if (user == null) {
                return ResponseEntity.notFound().build();
            }

            // Actualizează parola (fără criptare)
            user.setParola(newPassword);
            Utilizator updated = utilizatorBLL.updateUtilizator(user, id);

            if (updated != null) {
                return ResponseEntity.ok("Parola a fost resetată cu succes");
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la resetarea parolei");
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la resetarea parolei");
        }
    }

    @PostMapping("/generate-temp-password")
    public ResponseEntity<?> generateTempPassword(@RequestParam(defaultValue = "8") int length) {
        try {
            if (length < 3 || length > 32) {
                length = 8; // default sigur
            }

            String tempPassword = org.example.backendfitness.DataAccessLayer.Criptare.generateTempPassword(length);

            Map<String, Object> response = new HashMap<>();
            response.put("temp_password", tempPassword);
            response.put("length", tempPassword.length());
            response.put("instructions", "Această parolă poate fi folosită direct (fără criptare)");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Eroare la generarea parolei temporare");
        }
    }
}