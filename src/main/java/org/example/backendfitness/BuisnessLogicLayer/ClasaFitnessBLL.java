package org.example.backendfitness.BuisnessLogicLayer;


import org.example.backendfitness.DataAccessLayer.AntrenorDAO;
import org.example.backendfitness.DataAccessLayer.ClasaFitnessDAO;
import org.example.backendfitness.DataLayer.Antrenor;
import org.example.backendfitness.DataLayer.ClasaFitness;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Arrays;
@Service
public class ClasaFitnessBLL {
    private ClasaFitnessDAO clasaFitnessDAO;
    private AntrenorDAO antrenorDAO;

    private static final List<String> ZILE_VALIDE = Arrays.asList(
            "Luni", "Marti", "Miercuri", "Joi", "Vineri", "Sambata", "Duminica"
    );

    private static final List<String> NIVELURI_VALIDE = Arrays.asList(
            "Incepator", "Intermediar", "Avansat"
    );

    public ClasaFitnessBLL() {
        clasaFitnessDAO = new ClasaFitnessDAO();
        antrenorDAO = new AntrenorDAO();
    }

    private void validateClasaFitness(ClasaFitness clasa) {
        if (clasa.getNume() == null || clasa.getNume().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele clasei nu poate fi gol");
        }
        if (clasa.getAntrenor_id() == null) {
            throw new IllegalArgumentException("Antrenorul trebuie specificat");
        }

        // Verifică dacă antrenorul există și este activ
        Antrenor antrenor = antrenorDAO.findById(clasa.getAntrenor_id());
        if (antrenor == null || !antrenor.getActiv()) {
            throw new IllegalArgumentException("Antrenorul specificat nu există sau nu este activ");
        }

        if (clasa.getZiua_saptamanii() == null || !ZILE_VALIDE.contains(clasa.getZiua_saptamanii())) {
            throw new IllegalArgumentException("Ziua săptămânii trebuie să fie una din: " + String.join(", ", ZILE_VALIDE));
        }

        if (clasa.getOra_inceput() == null || clasa.getOra_sfarsit() == null) {
            throw new IllegalArgumentException("Ora de început și ora de sfârșit trebuie specificate");
        }

        if (clasa.getOra_inceput().after(clasa.getOra_sfarsit())) {
            throw new IllegalArgumentException("Ora de început trebuie să fie înaintea orei de sfârșit");
        }

        if (clasa.getDurata_minute() == null || clasa.getDurata_minute() <= 0) {
            throw new IllegalArgumentException("Durata trebuie să fie mai mare decât 0 minute");
        }

        if (clasa.getCapacitate_maxima() == null || clasa.getCapacitate_maxima() <= 0) {
            throw new IllegalArgumentException("Capacitatea maximă trebuie să fie mai mare decât 0");
        }

        if (clasa.getNivel_dificultate() == null || !NIVELURI_VALIDE.contains(clasa.getNivel_dificultate())) {
            throw new IllegalArgumentException("Nivelul de dificultate trebuie să fie unul din: " + String.join(", ", NIVELURI_VALIDE));
        }
    }

    public ClasaFitness addClasaFitness(ClasaFitness clasa) {
        validateClasaFitness(clasa);

        // Set default values
        if (clasa.getActiva() == null) {
            clasa.setActiva(true);
        }

        return clasaFitnessDAO.insert(clasa);
    }

    public ClasaFitness getClasaFitnessById(int id) {
        return clasaFitnessDAO.findById(id);
    }

    public List<ClasaFitness> getAllClaseFitness() {
        return clasaFitnessDAO.findAll();
    }

    public List<ClasaFitness> getActiveClaseFitness() {
        List<ClasaFitness> allClasses = clasaFitnessDAO.findAll();
        allClasses.removeIf(clasa -> !clasa.getActiva());
        return allClasses;
    }

    public List<ClasaFitness> getClaseFitnessByZi(String zi) {
        List<ClasaFitness> allClasses = clasaFitnessDAO.findAll();
        allClasses.removeIf(clasa -> !clasa.getActiva() || !clasa.getZiua_saptamanii().equals(zi));
        return allClasses;
    }

    public List<ClasaFitness> getClaseFitnessByAntrenor(int antrenorId) {
        List<ClasaFitness> allClasses = clasaFitnessDAO.findAll();
        allClasses.removeIf(clasa -> !clasa.getActiva() || !clasa.getAntrenor_id().equals(antrenorId));
        return allClasses;
    }

    public ClasaFitness updateClasaFitness(ClasaFitness clasa, int id) {
        ClasaFitness existingClass = clasaFitnessDAO.findById(id);

        if (existingClass != null) {
            validateClasaFitness(clasa);
            return clasaFitnessDAO.update(clasa, id);
        }
        return null;
    }

    public boolean deleteClasaFitness(int id) {
        ClasaFitness clasa = clasaFitnessDAO.findById(id);
        if (clasa != null) {
            clasaFitnessDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean activateDeactivateClasaFitness(int id, boolean activa) {
        ClasaFitness clasa = clasaFitnessDAO.findById(id);
        if (clasa != null) {
            clasa.setActiva(activa);
            clasaFitnessDAO.update(clasa, id);
            return true;
        }
        return false;
    }
}