package org.example.backendfitness.BuisnessLogicLayer;


import org.example.backendfitness.DataAccessLayer.AntrenorDAO;
import org.example.backendfitness.DataLayer.Antrenor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AntrenorBLL {
    private AntrenorDAO antrenorDAO;

    public AntrenorBLL() {
        antrenorDAO = new AntrenorDAO();
    }

    private void validateAntrenor(Antrenor antrenor) {
        if (antrenor.getNume() == null || antrenor.getNume().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele antrenorului nu poate fi gol");
        }
        if (antrenor.getSpecializare() == null || antrenor.getSpecializare().trim().isEmpty()) {
            throw new IllegalArgumentException("Specializarea nu poate fi goală");
        }
        if (antrenor.getEmail() != null && !antrenor.getEmail().trim().isEmpty() && !isValidEmail(antrenor.getEmail())) {
            throw new IllegalArgumentException("Format email invalid");
        }
        if (antrenor.getExperienta_ani() != null && antrenor.getExperienta_ani() < 0) {
            throw new IllegalArgumentException("Experiența nu poate fi negativă");
        }
    }

    private boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }

    public Antrenor addAntrenor(Antrenor antrenor) {
        validateAntrenor(antrenor);

        // Set default values
        if (antrenor.getActiv() == null) {
            antrenor.setActiv(true);
        }

        return antrenorDAO.insert(antrenor);
    }

    public Antrenor getAntrenorById(int id) {
        return antrenorDAO.findById(id);
    }

    public List<Antrenor> getAllAntrenori() {
        return antrenorDAO.findAll();
    }

    public List<Antrenor> getActiveAntrenori() {
        List<Antrenor> allTrainers = antrenorDAO.findAll();
        allTrainers.removeIf(antrenor -> !antrenor.getActiv());
        return allTrainers;
    }

    public Antrenor updateAntrenor(Antrenor antrenor, int id) {
        Antrenor existingTrainer = antrenorDAO.findById(id);

        if (existingTrainer != null) {
            validateAntrenor(antrenor);
            return antrenorDAO.update(antrenor, id);
        }
        return null;
    }

    public boolean deleteAntrenor(int id) {
        Antrenor antrenor = antrenorDAO.findById(id);
        if (antrenor != null) {
            antrenorDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean activateDeactivateAntrenor(int id, boolean activ) {
        Antrenor antrenor = antrenorDAO.findById(id);
        if (antrenor != null) {
            antrenor.setActiv(activ);
            antrenorDAO.update(antrenor, id);
            return true;
        }
        return false;
    }
}