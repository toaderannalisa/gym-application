package org.example.backendfitness.BuisnessLogicLayer;

import org.example.backendfitness.DataAccessLayer.Criptare;
import org.example.backendfitness.DataAccessLayer.UtilizatorDAO;
import org.example.backendfitness.DataLayer.Utilizator;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UtilizatorBLL {
    private UtilizatorDAO utilizatorDAO;

    public UtilizatorBLL() {
        utilizatorDAO = new UtilizatorDAO();
    }

    private void validateUtilizator(Utilizator utilizator) {
        if (utilizator.getNume() == null || utilizator.getNume().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele nu poate fi gol");
        }
        if (utilizator.getUsername() == null || utilizator.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Username-ul nu poate fi gol");
        }
        if (utilizator.getParola() == null || utilizator.getParola().trim().isEmpty()) {
            throw new IllegalArgumentException("Parola nu poate fi goală");
        }
        if (utilizator.getParola().trim().length() < 3) {
            throw new IllegalArgumentException("Parola trebuie să aibă cel puțin 3 caractere");
        }
        if (utilizator.getEmail() == null || utilizator.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email-ul nu poate fi gol");
        }
        if (!isValidEmail(utilizator.getEmail())) {
            throw new IllegalArgumentException("Format email invalid");
        }
        if (utilizator.getRol() == null || (!utilizator.getRol().equals("user") && !utilizator.getRol().equals("admin"))) {
            throw new IllegalArgumentException("Rolul trebuie să fie 'user' sau 'admin'");
        }
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public Utilizator addUtilizator(Utilizator utilizator) {
        validateUtilizator(utilizator);

        // Check if username already exists
        List<Utilizator> existingUsers = utilizatorDAO.findAll();
        for (Utilizator user : existingUsers) {
            if (user.getUsername().equals(utilizator.getUsername())) {
                throw new IllegalArgumentException("Username-ul există deja");
            }
            if (user.getEmail().equals(utilizator.getEmail())) {
                throw new IllegalArgumentException("Email-ul există deja");
            }
        }

        // Parola rămâne în clar - nu se mai criptează
        System.out.println("INFO: Adding user with plain text password: " + utilizator.getUsername());

        // Set default values
        if (utilizator.getActiv() == null) {
            utilizator.setActiv(true);
        }

        return utilizatorDAO.insert(utilizator);
    }

    public Utilizator getUtilizatorById(int id) {
        return utilizatorDAO.findById(id);
    }

    public List<Utilizator> getAllUtilizatori() {
        return utilizatorDAO.findAll();
    }

    public Utilizator updateUtilizator(Utilizator utilizator, int id) {
        Utilizator existingUser = utilizatorDAO.findById(id);

        if (existingUser != null) {
            // Validare pentru update
            if (utilizator.getNume() == null || utilizator.getNume().trim().isEmpty()) {
                throw new IllegalArgumentException("Numele nu poate fi gol");
            }
            if (utilizator.getUsername() == null || utilizator.getUsername().trim().isEmpty()) {
                throw new IllegalArgumentException("Username-ul nu poate fi gol");
            }
            if (utilizator.getEmail() == null || utilizator.getEmail().trim().isEmpty()) {
                throw new IllegalArgumentException("Email-ul nu poate fi gol");
            }
            if (!isValidEmail(utilizator.getEmail())) {
                throw new IllegalArgumentException("Format email invalid");
            }
            if (utilizator.getRol() == null || (!utilizator.getRol().equals("user") && !utilizator.getRol().equals("admin"))) {
                throw new IllegalArgumentException("Rolul trebuie să fie 'user' sau 'admin'");
            }

            // Gestionarea parolei la update - fără criptare
            if (utilizator.getParola() != null && !utilizator.getParola().trim().isEmpty()) {
                // Parola nouă furnizată - validează dar nu criptează
                if (utilizator.getParola().trim().length() < 3) {
                    throw new IllegalArgumentException("Parola trebuie să aibă cel puțin 3 caractere");
                }
                System.out.println("INFO: Password updated for user " + utilizator.getUsername());
            } else {
                // Păstrează parola existentă
                utilizator.setParola(existingUser.getParola());
                System.out.println("INFO: Keeping existing password for user " + utilizator.getUsername());
            }

            return utilizatorDAO.update(utilizator, id);
        }
        return null;
    }

    public Utilizator authenticateUser(String username, String password) {
        List<Utilizator> users = utilizatorDAO.findAll();

        for (Utilizator user : users) {
            // Comparație directă de parole - fără criptare
            if (user.getUsername().equals(username) &&
                    user.getParola().equals(password) &&
                    user.getActiv()) {
                System.out.println("INFO: Authentication successful for user: " + username);
                return user;
            }
        }

        System.out.println("WARNING: Authentication failed for user: " + username);
        return null;
    }

    public boolean deleteUtilizator(int id) {
        Utilizator user = utilizatorDAO.findById(id);
        if (user != null) {
            utilizatorDAO.deleteById(id);
            System.out.println("INFO: User deleted: " + user.getUsername());
            return true;
        }
        return false;
    }

    public List<Utilizator> getAllUtilizatoriWithoutPassword() {
        List<Utilizator> users = utilizatorDAO.findAll();

        // Hide passwords for security (even if they're plain text)
        for (Utilizator user : users) {
            user.setParola("***");
        }
        return users;
    }

    public boolean activateDeactivateUser(int id, boolean activ) {
        Utilizator user = utilizatorDAO.findById(id);
        if (user != null) {
            user.setActiv(activ);
            utilizatorDAO.update(user, id);
            System.out.println("INFO: User " + user.getUsername() + " " + (activ ? "activated" : "deactivated"));
            return true;
        }
        return false;
    }

    // Metode utilitare adiționale

    public boolean usernameExists(String username) {
        List<Utilizator> users = utilizatorDAO.findAll();
        return users.stream().anyMatch(user -> user.getUsername().equals(username));
    }

    public boolean emailExists(String email) {
        List<Utilizator> users = utilizatorDAO.findAll();
        return users.stream().anyMatch(user -> user.getEmail().equals(email));
    }

    public Utilizator getUserByUsername(String username) {
        List<Utilizator> users = utilizatorDAO.findAll();
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    public Utilizator getUserByEmail(String email) {
        List<Utilizator> users = utilizatorDAO.findAll();
        return users.stream()
                .filter(user -> user.getEmail().equals(email))
                .findFirst()
                .orElse(null);
    }

    public List<Utilizator> getUsersByRole(String role) {
        List<Utilizator> users = utilizatorDAO.findAll();
        users.removeIf(user -> !user.getRol().equals(role));
        return users;
    }

    public List<Utilizator> getActiveUsers() {
        List<Utilizator> users = utilizatorDAO.findAll();
        users.removeIf(user -> !user.getActiv());
        return users;
    }

    public boolean changePassword(int userId, String oldPassword, String newPassword) {
        Utilizator user = utilizatorDAO.findById(userId);
        if (user != null) {
            // Verifică parola veche
            if (user.getParola().equals(oldPassword)) {
                // Validează parola nouă
                if (newPassword == null || newPassword.trim().length() < 3) {
                    throw new IllegalArgumentException("Parola nouă trebuie să aibă cel puțin 3 caractere");
                }

                // Actualizează parola (fără criptare)
                user.setParola(newPassword);
                utilizatorDAO.update(user, userId);
                System.out.println("INFO: Password changed for user: " + user.getUsername());
                return true;
            } else {
                throw new IllegalArgumentException("Parola veche este incorectă");
            }
        }
        return false;
    }

    public boolean resetPassword(int userId, String newPassword) {
        Utilizator user = utilizatorDAO.findById(userId);
        if (user != null) {
            // Validează parola nouă
            if (newPassword == null || newPassword.trim().length() < 3) {
                throw new IllegalArgumentException("Parola nouă trebuie să aibă cel puțin 3 caractere");
            }

            // Actualizează parola (fără criptare)
            user.setParola(newPassword);
            utilizatorDAO.update(user, userId);
            System.out.println("INFO: Password reset for user: " + user.getUsername());
            return true;
        }
        return false;
    }

    // Statistici simple
    public int getTotalUsers() {
        return utilizatorDAO.findAll().size();
    }

    public int getActiveUsersCount() {
        return getActiveUsers().size();
    }

    public int getUsersByRoleCount(String role) {
        return getUsersByRole(role).size();
    }
}