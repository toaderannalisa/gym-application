package org.example.backendfitness.DataLayer;

import java.math.BigDecimal;

public class DetaliiComanda {
    private int detaliu_id;
    private int comanda_id;
    private int produs_id;
    private int cantitate;
    private BigDecimal pret_unitar;
    private BigDecimal subtotal; // This will be calculated automatically

    // Constructors
    public DetaliiComanda() {
    }

    public DetaliiComanda(int comanda_id, int produs_id, int cantitate, BigDecimal pret_unitar) {
        this.comanda_id = comanda_id;
        this.produs_id = produs_id;
        this.cantitate = cantitate;
        this.pret_unitar = pret_unitar;
        this.subtotal = pret_unitar.multiply(BigDecimal.valueOf(cantitate));
    }

    // Getters and Setters
    public int getDetaliu_id() {
        return detaliu_id;
    }

    public void setDetaliu_id(int detaliu_id) {
        this.detaliu_id = detaliu_id;
    }

    public int getComanda_id() {
        return comanda_id;
    }

    public void setComanda_id(int comanda_id) {
        this.comanda_id = comanda_id;
    }

    public int getProdus_id() {
        return produs_id;
    }

    public void setProdus_id(int produs_id) {
        this.produs_id = produs_id;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
        // Recalculate subtotal when quantity changes
        if (this.pret_unitar != null) {
            this.subtotal = this.pret_unitar.multiply(BigDecimal.valueOf(cantitate));
        }
    }

    public BigDecimal getPret_unitar() {
        return pret_unitar;
    }

    public void setPret_unitar(BigDecimal pret_unitar) {
        this.pret_unitar = pret_unitar;
        // Recalculate subtotal when price changes
        if (pret_unitar != null) {
            this.subtotal = pret_unitar.multiply(BigDecimal.valueOf(this.cantitate));
        }
    }

    public BigDecimal getSubtotal() {
        // Calculate subtotal if not already calculated
        if (subtotal == null && pret_unitar != null) {
            subtotal = pret_unitar.multiply(BigDecimal.valueOf(cantitate));
        }
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    // Calculate subtotal method
    public BigDecimal calculateSubtotal() {
        if (pret_unitar != null) {
            this.subtotal = pret_unitar.multiply(BigDecimal.valueOf(cantitate));
            return this.subtotal;
        }
        return BigDecimal.ZERO;
    }

    // toString method for debugging
    @Override
    public String toString() {
        return "DetaliiComanda{" +
                "detaliu_id=" + detaliu_id +
                ", comanda_id=" + comanda_id +
                ", produs_id=" + produs_id +
                ", cantitate=" + cantitate +
                ", pret_unitar=" + pret_unitar +
                ", subtotal=" + subtotal +
                '}';
    }
}