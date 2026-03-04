package org.example.backendfitness.BuisnessLogicLayer;



import org.example.backendfitness.DataAccessLayer.TipAbonamentDAO;
import org.example.backendfitness.DataLayer.TipAbonament;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
public class TipAbonamentBLL {
    private TipAbonamentDAO tipAbonamentDAO;

    public TipAbonamentBLL() {
        tipAbonamentDAO = new TipAbonamentDAO();
    }

    private void validateTipAbonament(TipAbonament tipAbonament) {
        if (tipAbonament.getNume() == null || tipAbonament.getNume().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele abonamentului nu poate fi gol");
        }
        if (tipAbonament.getPret() == null || tipAbonament.getPret().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Prețul trebuie să fie mai mare decât 0");
        }
        if (tipAbonament.getDurata_zile() == null || tipAbonament.getDurata_zile() <= 0) {
            throw new IllegalArgumentException("Durata în zile trebuie să fie mai mare decât 0");
        }
    }

    public TipAbonament addTipAbonament(TipAbonament tipAbonament) {
        validateTipAbonament(tipAbonament);

        // Set default values
        if (tipAbonament.getActiv() == null) {
            tipAbonament.setActiv(true);
        }

        return tipAbonamentDAO.insert(tipAbonament);
    }

    public TipAbonament getTipAbonamentById(int id) {
        return tipAbonamentDAO.findById(id);
    }

    public List<TipAbonament> getAllTipuriAbonamente() {
        return tipAbonamentDAO.findAll();
    }

    public List<TipAbonament> getActiveTipuriAbonamente() {
        List<TipAbonament> allTypes = tipAbonamentDAO.findAll();
        allTypes.removeIf(tip -> !tip.getActiv());
        return allTypes;
    }

    public TipAbonament updateTipAbonament(TipAbonament tipAbonament, int id) {
        TipAbonament existingType = tipAbonamentDAO.findById(id);

        if (existingType != null) {
            validateTipAbonament(tipAbonament);
            return tipAbonamentDAO.update(tipAbonament, id);
        }
        return null;
    }

    public boolean deleteTipAbonament(int id) {
        TipAbonament tipAbonament = tipAbonamentDAO.findById(id);
        if (tipAbonament != null) {
            tipAbonamentDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean activateDeactivateTipAbonament(int id, boolean activ) {
        TipAbonament tipAbonament = tipAbonamentDAO.findById(id);
        if (tipAbonament != null) {
            tipAbonament.setActiv(activ);
            tipAbonamentDAO.update(tipAbonament, id);
            return true;
        }
        return false;
    }
}