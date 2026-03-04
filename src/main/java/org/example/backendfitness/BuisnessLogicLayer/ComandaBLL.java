package org.example.backendfitness.BuisnessLogicLayer;

import org.example.backendfitness.DataAccessLayer.ComandaDAO;
import org.example.backendfitness.DataAccessLayer.DetaliiComandaDAO;
import org.example.backendfitness.DataAccessLayer.ProdusDAO;
import org.example.backendfitness.DataLayer.Comanda;
import org.example.backendfitness.DataLayer.DetaliiComanda;
import org.example.backendfitness.DataLayer.Produs;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

public class ComandaBLL {
    private final ComandaDAO comandaDAO = new ComandaDAO();
    private final DetaliiComandaDAO detaliiComandaDAO = new DetaliiComandaDAO();
    private final ProdusDAO produsDAO = new ProdusDAO();

    // COMANDA METHODS
    public List<Comanda> getAllComenzi() {
        return comandaDAO.findAll();
    }

    public Comanda getComandaById(int id) {
        return comandaDAO.findById(id);
    }

    public List<Comanda> getComenziByUserId(int userId) {
        return comandaDAO.findByUserId(userId);
    }

    public List<Comanda> getComenziByStatus(String status) {
        return comandaDAO.findByStatus(status);
    }

    public List<String> getAllStatusuri() {
        return comandaDAO.getAllStatuses("status");
    }

    public List<Comanda> getComenziByDateRange(Date startDate, Date endDate) {
        return comandaDAO.findByDateRange(startDate, endDate, "data_comanda");
    }

    public BigDecimal getTotalVanzariByPeriod(Date startDate, Date endDate) {
        return comandaDAO.getTotalSalesByPeriod(startDate, endDate);
    }

    public Comanda addComanda(Comanda comanda) {
        validateComanda(comanda);

        // Set default values if not provided
        if (comanda.getData_comanda() == null) {
            comanda.setData_comanda(new Date());
        }
        if (comanda.getStatus() == null || comanda.getStatus().isEmpty()) {
            comanda.setStatus("plasata");
        }
        if (comanda.getTotal() == null) {
            comanda.setTotal(BigDecimal.ZERO);
        }

        return comandaDAO.insert(comanda);
    }

    public Comanda createComandaWithDetails(Comanda comanda, List<DetaliiComanda> detaliiList) {
        // Validate inputs
        if (comanda == null) {
            throw new IllegalArgumentException("Comanda nu poate fi null");
        }
        if (detaliiList == null || detaliiList.isEmpty()) {
            throw new IllegalArgumentException("Comanda trebuie să aibă cel puțin un produs");
        }

        validateComanda(comanda);

        // Validate stock availability for all products
        for (DetaliiComanda detaliu : detaliiList) {
            validateDetaliiComanda(detaliu);

            Produs produs = produsDAO.findById(detaliu.getProdus_id());
            if (produs == null) {
                throw new IllegalArgumentException("Produsul cu ID " + detaliu.getProdus_id() + " nu există");
            }

            if (produs.getStoc() < detaliu.getCantitate()) {
                throw new IllegalArgumentException("Stoc insuficient pentru produsul " + produs.getNume() +
                        ". Disponibil: " + produs.getStoc() + ", solicitat: " + detaliu.getCantitate());
            }
        }

        try {
            // Create the order first
            Comanda newComanda = comandaDAO.insert(comanda);
            if (newComanda == null || newComanda.getComanda_id() == 0) {
                throw new RuntimeException("Eroare la crearea comenzii");
            }

            // Create order details and update stock
            for (DetaliiComanda detaliu : detaliiList) {
                // Set the order ID for this detail
                detaliu.setComanda_id(newComanda.getComanda_id());

                // Calculate subtotal
                BigDecimal subtotal = detaliu.getPret_unitar().multiply(BigDecimal.valueOf(detaliu.getCantitate()));

                // Insert the detail
                DetaliiComanda newDetaliu = detaliiComandaDAO.insert(detaliu);
                if (newDetaliu == null) {
                    throw new RuntimeException("Eroare la crearea detaliilor comenzii pentru produsul " + detaliu.getProdus_id());
                }

                // Update product stock
                boolean stockUpdated = produsDAO.decreaseStock(detaliu.getProdus_id(), detaliu.getCantitate());
                if (!stockUpdated) {
                    throw new RuntimeException("Eroare la actualizarea stocului pentru produsul " + detaliu.getProdus_id());
                }
            }

            return newComanda;

        } catch (Exception e) {
            // If anything fails, we should ideally rollback the transaction
            // For now, log the error and rethrow
            System.err.println("Error creating order with details: " + e.getMessage());
            throw new RuntimeException("Eroare la crearea comenzii: " + e.getMessage());
        }
    }

    public Comanda updateComanda(Comanda comanda, int id) {
        validateComanda(comanda);
        return comandaDAO.update(comanda, id);
    }

    public boolean updateComandaStatus(int id, String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status-ul nu poate fi gol");
        }

        // Validate status values
        String[] validStatuses = {"plasata", "pregatire", "gata", "livrata", "anulata"};
        boolean validStatus = false;
        for (String validStatusValue : validStatuses) {
            if (validStatusValue.equals(status)) {
                validStatus = true;
                break;
            }
        }
        if (!validStatus) {
            throw new IllegalArgumentException("Status invalid: " + status);
        }

        return comandaDAO.updateStatus(id, status);
    }

    public boolean deleteComanda(int id) {
        return comandaDAO.deleteById(id);
    }

    // DETALII COMANDA METHODS
    public List<DetaliiComanda> getAllDetaliiComanda() {
        return detaliiComandaDAO.findAll();
    }

    public DetaliiComanda getDetaliiComandaById(int id) {
        return detaliiComandaDAO.findById(id);
    }

    public List<DetaliiComanda> getDetaliiByComandaId(int comandaId) {
        return detaliiComandaDAO.findByOrderId(comandaId);
    }

    public DetaliiComanda addDetaliiComanda(DetaliiComanda detalii) {
        validateDetaliiComanda(detalii);

        // Check if order exists
        Comanda comanda = comandaDAO.findById(detalii.getComanda_id());
        if (comanda == null) {
            throw new IllegalArgumentException("Comanda cu ID " + detalii.getComanda_id() + " nu există");
        }

        // Check if product exists and has sufficient stock
        Produs produs = produsDAO.findById(detalii.getProdus_id());
        if (produs == null) {
            throw new IllegalArgumentException("Produsul cu ID " + detalii.getProdus_id() + " nu există");
        }
        if (produs.getStoc() < detalii.getCantitate()) {
            throw new IllegalArgumentException("Stoc insuficient pentru produsul " + produs.getNume());
        }

        return detaliiComandaDAO.insert(detalii);
    }

    public boolean deleteDetaliiComanda(int id) {
        return detaliiComandaDAO.deleteById(id);
    }

    // VALIDATION METHODS
    private void validateComanda(Comanda comanda) {
        if (comanda == null) {
            throw new IllegalArgumentException("Comanda nu poate fi null");
        }
        if (comanda.getUser_id() <= 0) {
            throw new IllegalArgumentException("ID-ul utilizatorului este invalid");
        }
        if (comanda.getTotal() != null && comanda.getTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Totalul comenzii nu poate fi negativ");
        }
    }

    private void validateDetaliiComanda(DetaliiComanda detalii) {
        if (detalii == null) {
            throw new IllegalArgumentException("Detaliile comenzii nu pot fi null");
        }
        if (detalii.getProdus_id() <= 0) {
            throw new IllegalArgumentException("ID-ul produsului este invalid");
        }
        if (detalii.getCantitate() <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie să fie mai mare decât 0");
        }
        if (detalii.getPret_unitar() == null || detalii.getPret_unitar().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Prețul unitar trebuie să fie mai mare decât 0");
        }
    }
}