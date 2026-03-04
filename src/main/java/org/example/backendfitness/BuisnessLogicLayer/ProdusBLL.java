package org.example.backendfitness.BuisnessLogicLayer;

import org.example.backendfitness.DataAccessLayer.ProdusDAO;
import org.example.backendfitness.DataLayer.Produs;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
@Service
public class ProdusBLL {
    private ProdusDAO produsDAO;

    private static final List<String> CATEGORII_VALIDE = Arrays.asList(
            "Suplimente", "Bauturi Proteice", "Accesorii", "Imbracaminte", "Altele"
    );

    public ProdusBLL() {
        produsDAO = new ProdusDAO();
    }

    private void validateProdus(Produs produs) {
        if (produs.getNume() == null || produs.getNume().trim().isEmpty()) {
            throw new IllegalArgumentException("Numele produsului nu poate fi gol");
        }

        if (produs.getPret() == null || produs.getPret().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Prețul trebuie să fie mai mare decât 0");
        }

        if (produs.getCategorie() == null || !CATEGORII_VALIDE.contains(produs.getCategorie())) {
            throw new IllegalArgumentException("Categoria trebuie să fie una din: " + String.join(", ", CATEGORII_VALIDE));
        }

        if (produs.getStoc() == null || produs.getStoc() < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ");
        }
    }

    public Produs addProdus(Produs produs) {
        validateProdus(produs);

        // Set default values
        if (produs.getActiv() == null) {
            produs.setActiv(true);
        }

        if (produs.getStoc() == null) {
            produs.setStoc(0);
        }

        return produsDAO.insert(produs);
    }

    public Produs getProdusById(int id) {
        return produsDAO.findById(id);
    }

    public List<Produs> getAllProduse() {
        return produsDAO.findAll();
    }

    public List<Produs> getActiveProduse() {
        List<Produs> allProducts = produsDAO.findAll();
        allProducts.removeIf(produs -> !produs.getActiv());
        return allProducts;
    }

    public List<Produs> getProduseByCategorie(String categorie) {
        List<Produs> allProducts = produsDAO.findAll();
        allProducts.removeIf(produs -> !produs.getActiv() || !produs.getCategorie().equals(categorie));
        return allProducts;
    }

    public List<Produs> getProduseInStoc() {
        List<Produs> allProducts = produsDAO.findAll();
        allProducts.removeIf(produs -> !produs.getActiv() || produs.getStoc() <= 0);
        return allProducts;
    }

    public List<Produs> getProduseByCategorieSiStoc(String categorie) {
        List<Produs> products = getProduseByCategorie(categorie);
        products.removeIf(produs -> produs.getStoc() <= 0);
        return products;
    }

    public Produs updateProdus(Produs produs, int id) {
        Produs existingProduct = produsDAO.findById(id);

        if (existingProduct != null) {
            validateProdus(produs);
            return produsDAO.update(produs, id);
        }
        return null;
    }

    public boolean deleteProdus(int id) {
        Produs produs = produsDAO.findById(id);
        if (produs != null) {
            produsDAO.deleteById(id);
            return true;
        }
        return false;
    }

    public boolean activateDeactivateProdus(int id, boolean activ) {
        Produs produs = produsDAO.findById(id);
        if (produs != null) {
            produs.setActiv(activ);
            produsDAO.update(produs, id);
            return true;
        }
        return false;
    }

    public boolean updateStoc(int produsId, int newStoc) {
        if (newStoc < 0) {
            throw new IllegalArgumentException("Stocul nu poate fi negativ");
        }

        Produs produs = produsDAO.findById(produsId);
        if (produs != null) {
            produs.setStoc(newStoc);
            produsDAO.update(produs, produsId);
            return true;
        }
        return false;
    }

    public boolean decreaseStoc(int produsId, int cantitate) {
        if (cantitate <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie să fie pozitivă");
        }

        Produs produs = produsDAO.findById(produsId);
        if (produs != null) {
            if (produs.getStoc() >= cantitate) {
                produs.setStoc(produs.getStoc() - cantitate);
                produsDAO.update(produs, produsId);
                return true;
            } else {
                throw new IllegalArgumentException("Stoc insuficient. Disponibil: " + produs.getStoc());
            }
        }
        return false;
    }

    public boolean increaseStoc(int produsId, int cantitate) {
        if (cantitate <= 0) {
            throw new IllegalArgumentException("Cantitatea trebuie să fie pozitivă");
        }

        Produs produs = produsDAO.findById(produsId);
        if (produs != null) {
            produs.setStoc(produs.getStoc() + cantitate);
            produsDAO.update(produs, produsId);
            return true;
        }
        return false;
    }

    public boolean isAvailable(int produsId, int cantitate) {
        Produs produs = produsDAO.findById(produsId);
        return produs != null && produs.getActiv() && produs.getStoc() >= cantitate;
    }

    public List<Produs> getProduseWithLowStock(int threshold) {
        List<Produs> allProducts = produsDAO.findAll();
        allProducts.removeIf(produs -> !produs.getActiv() || produs.getStoc() > threshold);
        return allProducts;
    }

    public List<String> getAllCategorii() {
        return CATEGORII_VALIDE;
    }
}