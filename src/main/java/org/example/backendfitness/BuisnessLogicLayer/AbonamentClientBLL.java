package org.example.backendfitness.BuisnessLogicLayer;


import org.example.backendfitness.DataAccessLayer.AbonamentClientDAO;
import org.example.backendfitness.DataAccessLayer.TipAbonamentDAO;
import org.example.backendfitness.DataAccessLayer.UtilizatorDAO;
import org.example.backendfitness.DataLayer.AbonamentClient;
import org.example.backendfitness.DataLayer.TipAbonament;
import org.example.backendfitness.DataLayer.Utilizator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
@Service
public class AbonamentClientBLL {
    private AbonamentClientDAO abonamentClientDAO;
    private UtilizatorDAO utilizatorDAO;
    private TipAbonamentDAO tipAbonamentDAO;

    public AbonamentClientBLL() {
        abonamentClientDAO = new AbonamentClientDAO();
        utilizatorDAO = new UtilizatorDAO();
        tipAbonamentDAO = new TipAbonamentDAO();
    }

    private void validateAbonamentClient(AbonamentClient abonament) {
        if (abonament.getUser_id() == null) {
            throw new IllegalArgumentException("ID-ul utilizatorului trebuie specificat");
        }

        // Verifică dacă utilizatorul există și este activ
        Utilizator utilizator = utilizatorDAO.findById(abonament.getUser_id());
        if (utilizator == null || !utilizator.getActiv()) {
            throw new IllegalArgumentException("Utilizatorul specificat nu există sau nu este activ");
        }

        if (abonament.getTip_abonament_id() == null) {
            throw new IllegalArgumentException("Tipul de abonament trebuie specificat");
        }

        // Verifică dacă tipul de abonament există și este activ
        TipAbonament tipAbonament = tipAbonamentDAO.findById(abonament.getTip_abonament_id());
        if (tipAbonament == null || !tipAbonament.getActiv()) {
            throw new IllegalArgumentException("Tipul de abonament specificat nu există sau nu este activ");
        }

        if (abonament.getData_inceput() == null) {
            throw new IllegalArgumentException("Data de început trebuie specificată");
        }

        if (abonament.getPret_platit() == null || abonament.getPret_platit().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Prețul plătit trebuie să fie mai mare decât 0");
        }
    }

    public AbonamentClient addAbonamentClient(AbonamentClient abonament) {
        validateAbonamentClient(abonament);

        // Calculează data de expirare bazată pe tipul de abonament
        TipAbonament tipAbonament = tipAbonamentDAO.findById(abonament.getTip_abonament_id());
        Calendar cal = Calendar.getInstance();
        cal.setTime(abonament.getData_inceput());
        cal.add(Calendar.DAY_OF_MONTH, tipAbonament.getDurata_zile());
        abonament.setData_expirare(cal.getTime());

        // Set default values
        if (abonament.getActiv() == null) {
            abonament.setActiv(true);
        }

        return abonamentClientDAO.insert(abonament);
    }

    public AbonamentClient getAbonamentClientById(int id) {
        return abonamentClientDAO.findById(id);
    }

    public List<AbonamentClient> getAllAbonamenteClienti() {
        return abonamentClientDAO.findAll();
    }

    public List<AbonamentClient> getAbonamenteByUserId(int userId) {
        List<AbonamentClient> allSubscriptions = abonamentClientDAO.findAll();
        allSubscriptions.removeIf(abonament -> !abonament.getUser_id().equals(userId));
        return allSubscriptions;
    }

    public List<AbonamentClient> getActiveAbonamenteByUserId(int userId) {
        List<AbonamentClient> userSubscriptions = getAbonamenteByUserId(userId);
        Date currentDate = new Date();
        userSubscriptions.removeIf(abonament ->
                !abonament.getActiv() ||
                        abonament.getData_expirare().before(currentDate)
        );
        return userSubscriptions;
    }

    public AbonamentClient getCurrentActiveAbonament(int userId) {
        List<AbonamentClient> activeSubscriptions = getActiveAbonamenteByUserId(userId);

        // Returnează abonamentul cu cea mai îndepărtată dată de expirare
        AbonamentClient currentSubscription = null;
        for (AbonamentClient subscription : activeSubscriptions) {
            if (currentSubscription == null ||
                    subscription.getData_expirare().after(currentSubscription.getData_expirare())) {
                currentSubscription = subscription;
            }
        }

        return currentSubscription;
    }

    public boolean hasValidAbonament(int userId) {
        return getCurrentActiveAbonament(userId) != null;
    }

    public List<AbonamentClient> getExpiringAbonamente(int days) {
        List<AbonamentClient> allSubscriptions = abonamentClientDAO.findAll();
        Date currentDate = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(currentDate);
        cal.add(Calendar.DAY_OF_MONTH, days);
        Date futureDate = cal.getTime();

        allSubscriptions.removeIf(abonament ->
                !abonament.getActiv() ||
                        abonament.getData_expirare().before(currentDate) ||
                        abonament.getData_expirare().after(futureDate)
        );

        return allSubscriptions;
    }

    public AbonamentClient updateAbonamentClient(AbonamentClient abonament, int id) {
        AbonamentClient existingSubscription = abonamentClientDAO.findById(id);

        if (existingSubscription != null) {
            validateAbonamentClient(abonament);

            // Recalculează data de expirare dacă s-a schimbat tipul de abonament sau data de început
            TipAbonament tipAbonament = tipAbonamentDAO.findById(abonament.getTip_abonament_id());
            Calendar cal = Calendar.getInstance();
            cal.setTime(abonament.getData_inceput());
            cal.add(Calendar.DAY_OF_MONTH, tipAbonament.getDurata_zile());
            abonament.setData_expirare(cal.getTime());

            return abonamentClientDAO.update(abonament, id);
        }
        return null;
    }

    public boolean deleteAbonamentClient(int id) {
        AbonamentClient abonament = abonamentClientDAO.findById(id);
        if (abonament != null) {
            abonamentClientDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean activateDeactivateAbonament(int id, boolean activ) {
        AbonamentClient abonament = abonamentClientDAO.findById(id);
        if (abonament != null) {
            abonament.setActiv(activ);
            abonamentClientDAO.update(abonament, id);
            return true;
        }
        return false;
    }

    public boolean extendAbonament(int abonamentId, int extraDays) {
        AbonamentClient abonament = abonamentClientDAO.findById(abonamentId);
        if (abonament != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(abonament.getData_expirare());
            cal.add(Calendar.DAY_OF_MONTH, extraDays);
            abonament.setData_expirare(cal.getTime());

            abonamentClientDAO.update(abonament, abonamentId);
            return true;
        }
        return false;
    }
}