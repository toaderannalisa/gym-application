package org.example.backendfitness.BuisnessLogicLayer;

import org.example.backendfitness.DataAccessLayer.AbonamentClientDAO;
import org.example.backendfitness.DataAccessLayer.ComandaDAO;
import org.example.backendfitness.DataAccessLayer.PlataDAO;
import org.example.backendfitness.DataAccessLayer.UtilizatorDAO;
import org.example.backendfitness.DataLayer.AbonamentClient;
import org.example.backendfitness.DataLayer.Comanda;
import org.example.backendfitness.DataLayer.Plata;
import org.example.backendfitness.DataLayer.Utilizator;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
@Service
public class PlataBLL {
    private PlataDAO plataDAO;
    private UtilizatorDAO utilizatorDAO;
    private ComandaDAO comandaDAO;
    private AbonamentClientDAO abonamentClientDAO;

    private static final List<String> TIPURI_PLATA_VALIDE = Arrays.asList(
            "abonament", "comanda"
    );

    private static final List<String> METODE_PLATA_VALIDE = Arrays.asList(
            "cash", "card", "transfer"
    );

    private static final List<String> STATUS_VALIDE = Arrays.asList(
            "pending", "completata", "esuata"
    );

    public PlataBLL() {
        plataDAO = new PlataDAO();
        utilizatorDAO = new UtilizatorDAO();
        comandaDAO = new ComandaDAO();
        abonamentClientDAO = new AbonamentClientDAO();
    }

    private void validatePlata(Plata plata) {
        if (plata.getUser_id() == null) {
            throw new IllegalArgumentException("ID-ul utilizatorului trebuie specificat");
        }

        // Verifică dacă utilizatorul există și este activ
        Utilizator utilizator = utilizatorDAO.findById(plata.getUser_id());
        if (utilizator == null || !utilizator.getActiv()) {
            throw new IllegalArgumentException("Utilizatorul specificat nu există sau nu este activ");
        }

        if (plata.getTip_plata() == null || !TIPURI_PLATA_VALIDE.contains(plata.getTip_plata())) {
            throw new IllegalArgumentException("Tipul plății trebuie să fie unul din: " + String.join(", ", TIPURI_PLATA_VALIDE));
        }

        if (plata.getReferinta_id() == null) {
            throw new IllegalArgumentException("ID-ul de referință trebuie specificat");
        }

        // Verifică dacă referința există în funcție de tipul plății
        if ("abonament".equals(plata.getTip_plata())) {
            AbonamentClient abonament = abonamentClientDAO.findById(plata.getReferinta_id());
            if (abonament == null) {
                throw new IllegalArgumentException("Abonamentul specificat nu există");
            }
        } else if ("comanda".equals(plata.getTip_plata())) {
            Comanda comanda = comandaDAO.findById(plata.getReferinta_id());
            if (comanda == null) {
                throw new IllegalArgumentException("Comanda specificată nu există");
            }
        }

        if (plata.getSuma() == null || plata.getSuma().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Suma trebuie să fie mai mare decât 0");
        }

        if (plata.getMetoda_plata() == null || !METODE_PLATA_VALIDE.contains(plata.getMetoda_plata())) {
            throw new IllegalArgumentException("Metoda de plată trebuie să fie una din: " + String.join(", ", METODE_PLATA_VALIDE));
        }

        if (plata.getStatus() != null && !STATUS_VALIDE.contains(plata.getStatus())) {
            throw new IllegalArgumentException("Status-ul trebuie să fie unul din: " + String.join(", ", STATUS_VALIDE));
        }
    }

    public Plata addPlata(Plata plata) {
        validatePlata(plata);

        // Set default values
        if (plata.getStatus() == null) {
            plata.setStatus("pending");
        }

        return plataDAO.insert(plata);
    }

    public Plata getPlataById(int id) {
        return plataDAO.findById(id);
    }

    public List<Plata> getAllPlati() {
        return plataDAO.findAll();
    }

    public List<Plata> getPlatiByUserId(int userId) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata -> !plata.getUser_id().equals(userId));
        return allPayments;
    }

    public List<Plata> getPlatiByTip(String tipPlata) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata -> !plata.getTip_plata().equals(tipPlata));
        return allPayments;
    }

    public List<Plata> getPlatiByStatus(String status) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata -> !plata.getStatus().equals(status));
        return allPayments;
    }

    public List<Plata> getPlatiByMetoda(String metodaPlata) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata -> !plata.getMetoda_plata().equals(metodaPlata));
        return allPayments;
    }

    public List<Plata> getPlatiByDateRange(Date startDate, Date endDate) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata ->
                plata.getData_plata().before(startDate) ||
                        plata.getData_plata().after(endDate)
        );
        return allPayments;
    }

    public List<Plata> getPlatiForReference(String tipPlata, int referintaId) {
        List<Plata> allPayments = plataDAO.findAll();
        allPayments.removeIf(plata ->
                !plata.getTip_plata().equals(tipPlata) ||
                        !plata.getReferinta_id().equals(referintaId)
        );
        return allPayments;
    }

    public Plata updatePlata(Plata plata, int id) {
        Plata existingPayment = plataDAO.findById(id);

        if (existingPayment != null) {
            validatePlata(plata);
            return plataDAO.update(plata, id);
        }
        return null;
    }

    public boolean updatePlataStatus(int plataId, String newStatus) {
        if (!STATUS_VALIDE.contains(newStatus)) {
            throw new IllegalArgumentException("Status invalid: " + newStatus);
        }

        Plata plata = plataDAO.findById(plataId);
        if (plata != null) {
            plata.setStatus(newStatus);
            plataDAO.update(plata, plataId);
            return true;
        }
        return false;
    }

    public boolean deletePlata(int id) {
        Plata plata = plataDAO.findById(id);
        if (plata != null) {
            plataDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public BigDecimal getTotalPlatiByPeriod(Date startDate, Date endDate) {
        List<Plata> payments = getPlatiByDateRange(startDate, endDate);
        BigDecimal total = BigDecimal.ZERO;

        for (Plata plata : payments) {
            if ("completata".equals(plata.getStatus())) {
                total = total.add(plata.getSuma());
            }
        }

        return total;
    }

    public BigDecimal getTotalPlatiByTip(String tipPlata, Date startDate, Date endDate) {
        List<Plata> payments = getPlatiByDateRange(startDate, endDate);
        BigDecimal total = BigDecimal.ZERO;

        for (Plata plata : payments) {
            if ("completata".equals(plata.getStatus()) && plata.getTip_plata().equals(tipPlata)) {
                total = total.add(plata.getSuma());
            }
        }

        return total;
    }

    public BigDecimal getTotalPlatiByMetoda(String metodaPlata, Date startDate, Date endDate) {
        List<Plata> payments = getPlatiByDateRange(startDate, endDate);
        BigDecimal total = BigDecimal.ZERO;

        for (Plata plata : payments) {
            if ("completata".equals(plata.getStatus()) && plata.getMetoda_plata().equals(metodaPlata)) {
                total = total.add(plata.getSuma());
            }
        }

        return total;
    }

    public boolean hasCompletedPaymentForReference(String tipPlata, int referintaId) {
        List<Plata> payments = getPlatiForReference(tipPlata, referintaId);
        return payments.stream().anyMatch(plata -> "completata".equals(plata.getStatus()));
    }

    public List<String> getAllTipuriPlata() {
        return TIPURI_PLATA_VALIDE;
    }

    public List<String> getAllMetodePlata() {
        return METODE_PLATA_VALIDE;
    }

    public List<String> getAllStatusuriPlata() {
        return STATUS_VALIDE;
    }

    // Metodă utilă pentru procesarea automată a plăților
    public Plata processPayment(int userId, String tipPlata, int referintaId, BigDecimal suma, String metodaPlata) {
        Plata plata = new Plata();
        plata.setUser_id(userId);
        plata.setTip_plata(tipPlata);
        plata.setReferinta_id(referintaId);
        plata.setSuma(suma);
        plata.setMetoda_plata(metodaPlata);
        plata.setStatus("completata"); // Considerăm plata ca fiind completată automat

        return addPlata(plata);
    }
}