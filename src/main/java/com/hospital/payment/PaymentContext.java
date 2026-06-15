package com.hospital.payment;

import com.hospital.model.Facture;

public class PaymentContext {
    private PaymentStrategy strategy;

    public PaymentContext(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // Strategy : le comportement change selon le mode choisi.
    public String payer(Facture facture) {
        return strategy.payer(facture);
    }
}
