package org.example.backendfitness.BuisnessLogicLayer;

import org.example.backendfitness.DataAccessLayer.ClasaFitnessDAO;
import org.example.backendfitness.DataAccessLayer.ProgramareClasaDAO;
import org.example.backendfitness.DataAccessLayer.UtilizatorDAO;
import org.example.backendfitness.DataLayer.ClasaFitness;
import org.example.backendfitness.DataLayer.ProgramareClasa;
import org.example.backendfitness.DataLayer.Utilizator;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
@Service
public class ProgramareClasaBLL {
    private ProgramareClasaDAO programareClasaDAO;
    private UtilizatorDAO utilizatorDAO;
    private ClasaFitnessDAO clasaFitnessDAO;
    private AbonamentClientBLL abonamentClientBLL;

    private static final List<String> STATUS_VALIDE = Arrays.asList(
            "confirmata", "anulata", "finalizata"
    );

    public ProgramareClasaBLL() {
        programareClasaDAO = new ProgramareClasaDAO();
        utilizatorDAO = new UtilizatorDAO();
        clasaFitnessDAO = new ClasaFitnessDAO();
        abonamentClientBLL = new AbonamentClientBLL();
    }

    private void validateProgramareClasa(ProgramareClasa programare) {
        if (programare.getUser_id() == null) {
            throw new IllegalArgumentException("ID-ul utilizatorului trebuie specificat");
        }

        // Verifică dacă utilizatorul există și este activ
        Utilizator utilizator = utilizatorDAO.findById(programare.getUser_id());
        if (utilizator == null || !utilizator.getActiv()) {
            throw new IllegalArgumentException("Utilizatorul specificat nu există sau nu este activ");
        }

        // Verifică dacă utilizatorul are abonament valid
        if (!abonamentClientBLL.hasValidAbonament(programare.getUser_id())) {
            throw new IllegalArgumentException("Utilizatorul nu are un abonament valid");
        }

        if (programare.getClasa_id() == null) {
            throw new IllegalArgumentException("ID-ul clasei trebuie specificat");
        }

        // Verifică dacă clasa există și este activă
        ClasaFitness clasa = clasaFitnessDAO.findById(programare.getClasa_id());
        if (clasa == null || !clasa.getActiva()) {
            throw new IllegalArgumentException("Clasa specificată nu există sau nu este activă");
        }

        if (programare.getData_programarii() == null) {
            throw new IllegalArgumentException("Data programării trebuie specificată");
        }

        // Verifică dacă data programării este în viitor
        Date currentDate = new Date();
        if (programare.getData_programarii().before(currentDate)) {
            throw new IllegalArgumentException("Nu se pot face programări pentru date din trecut");
        }

        // Verifică dacă ziua programării corespunde cu ziua săptămânii a clasei
        Calendar cal = Calendar.getInstance();
        cal.setTime(programare.getData_programarii());
        String ziuaProgramarii = getZiuaSaptamanii(cal.get(Calendar.DAY_OF_WEEK));

        if (!ziuaProgramarii.equals(clasa.getZiua_saptamanii())) {
            throw new IllegalArgumentException("Ziua programării nu corespunde cu ziua clasei (" + clasa.getZiua_saptamanii() + ")");
        }

        if (programare.getStatus() != null && !STATUS_VALIDE.contains(programare.getStatus())) {
            throw new IllegalArgumentException("Status-ul trebuie să fie unul din: " + String.join(", ", STATUS_VALIDE));
        }
    }

    private String getZiuaSaptamanii(int dayOfWeek) {
        switch (dayOfWeek) {
            case Calendar.MONDAY: return "Luni";
            case Calendar.TUESDAY: return "Marti";
            case Calendar.WEDNESDAY: return "Miercuri";
            case Calendar.THURSDAY: return "Joi";
            case Calendar.FRIDAY: return "Vineri";
            case Calendar.SATURDAY: return "Sambata";
            case Calendar.SUNDAY: return "Duminica";
            default: return "";
        }
    }

    public ProgramareClasa addProgramareClasa(ProgramareClasa programare) {
        validateProgramareClasa(programare);

        // Verifică dacă utilizatorul nu are deja o programare pentru aceeași clasă în aceeași zi
        List<ProgramareClasa> existingBookings = getProgramariByUserAndDate(
                programare.getUser_id(),
                programare.getData_programarii()
        );

        for (ProgramareClasa existing : existingBookings) {
            if (existing.getClasa_id().equals(programare.getClasa_id()) &&
                    "confirmata".equals(existing.getStatus())) {
                throw new IllegalArgumentException("Utilizatorul are deja o programare confirmată pentru această clasă în această zi");
            }
        }

        // Verifică capacitatea clasei
        ClasaFitness clasa = clasaFitnessDAO.findById(programare.getClasa_id());
        int programariConfirmate = getProgramariConfirmateForClasaAndDate(
                programare.getClasa_id(),
                programare.getData_programarii()
        ).size();

        if (programariConfirmate >= clasa.getCapacitate_maxima()) {
            throw new IllegalArgumentException("Clasa a atins capacitatea maximă pentru această dată");
        }

        // Set default values
        if (programare.getStatus() == null) {
            programare.setStatus("confirmata");
        }

        return programareClasaDAO.insert(programare);
    }

    public ProgramareClasa getProgramareClasaById(int id) {
        return programareClasaDAO.findById(id);
    }

    public List<ProgramareClasa> getAllProgramariClase() {
        return programareClasaDAO.findAll();
    }

    public List<ProgramareClasa> getProgramariByUserId(int userId) {
        List<ProgramareClasa> allBookings = programareClasaDAO.findAll();
        allBookings.removeIf(programare -> !programare.getUser_id().equals(userId));
        return allBookings;
    }

    public List<ProgramareClasa> getProgramariByUserAndDate(int userId, Date date) {
        List<ProgramareClasa> userBookings = getProgramariByUserId(userId);

        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date);
        cal1.set(Calendar.HOUR_OF_DAY, 0);
        cal1.set(Calendar.MINUTE, 0);
        cal1.set(Calendar.SECOND, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        Date startOfDay = cal1.getTime();

        cal1.add(Calendar.DAY_OF_MONTH, 1);
        Date startOfNextDay = cal1.getTime();

        userBookings.removeIf(programare ->
                programare.getData_programarii().before(startOfDay) ||
                        programare.getData_programarii().after(startOfNextDay)
        );

        return userBookings;
    }

    public List<ProgramareClasa> getProgramariConfirmateForClasaAndDate(int clasaId, Date date) {
        List<ProgramareClasa> allBookings = programareClasaDAO.findAll();

        Calendar cal1 = Calendar.getInstance();
        cal1.setTime(date);
        cal1.set(Calendar.HOUR_OF_DAY, 0);
        cal1.set(Calendar.MINUTE, 0);
        cal1.set(Calendar.SECOND, 0);
        cal1.set(Calendar.MILLISECOND, 0);
        Date startOfDay = cal1.getTime();

        cal1.add(Calendar.DAY_OF_MONTH, 1);
        Date startOfNextDay = cal1.getTime();

        allBookings.removeIf(programare ->
                !programare.getClasa_id().equals(clasaId) ||
                        !"confirmata".equals(programare.getStatus()) ||
                        programare.getData_programarii().before(startOfDay) ||
                        programare.getData_programarii().after(startOfNextDay)
        );

        return allBookings;
    }

    public List<ProgramareClasa> getProgramariByClasaId(int clasaId) {
        List<ProgramareClasa> allBookings = programareClasaDAO.findAll();
        allBookings.removeIf(programare -> !programare.getClasa_id().equals(clasaId));
        return allBookings;
    }

    public ProgramareClasa updateProgramareClasa(ProgramareClasa programare, int id) {
        ProgramareClasa existingBooking = programareClasaDAO.findById(id);

        if (existingBooking != null) {
            validateProgramareClasa(programare);
            return programareClasaDAO.update(programare, id);
        }
        return null;
    }

    public boolean cancelProgramare(int id) {
        ProgramareClasa programare = programareClasaDAO.findById(id);
        if (programare != null && "confirmata".equals(programare.getStatus())) {
            programare.setStatus("anulata");
            programareClasaDAO.update(programare, id);
            return true;
        }
        return false;
    }

    public boolean finalizeProgramare(int id) {
        ProgramareClasa programare = programareClasaDAO.findById(id);
        if (programare != null && "confirmata".equals(programare.getStatus())) {
            programare.setStatus("finalizata");
            programareClasaDAO.update(programare, id);
            return true;
        }
        return false;
    }

    public boolean deleteProgramareClasa(int id) {
        ProgramareClasa programare = programareClasaDAO.findById(id);
        if (programare != null) {
            programareClasaDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public int getAvailableSpots(int clasaId, Date date) {
        ClasaFitness clasa = clasaFitnessDAO.findById(clasaId);
        if (clasa == null) return 0;

        int confirmedBookings = getProgramariConfirmateForClasaAndDate(clasaId, date).size();
        return Math.max(0, clasa.getCapacitate_maxima() - confirmedBookings);
    }
}