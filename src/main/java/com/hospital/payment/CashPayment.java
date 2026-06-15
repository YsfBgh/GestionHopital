package com.hospital.payment;

import com.hospital.model.Facture;

public class CashPayment implements PaymentStrategy {
    @Override
    public String payer(Facture facture) {
        facture.marquerPayee(getNom());
        return "Paiement espece accepte pour la facture #" + facture.getId();
    }

    @Override
    public String getNom() {
        return "CASH";
    }
}
