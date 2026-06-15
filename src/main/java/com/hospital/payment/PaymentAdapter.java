package com.hospital.payment;

import com.hospital.model.Facture;
import com.hospital.payment.external.AncienServicePaiement;

public class PaymentAdapter implements PaymentStrategy {
    private final AncienServicePaiement ancienServicePaiement;

    public PaymentAdapter(AncienServicePaiement ancienServicePaiement) {
        this.ancienServicePaiement = ancienServicePaiement;
    }

    @Override
    public String payer(Facture facture) {
        // Adapter : convertit notre Facture vers l'ancien service de paiement.
        boolean ok = ancienServicePaiement.reglerMontant(facture.getMontant(), "FACT-" + facture.getId());
        if (ok) {
            facture.marquerPayee(getNom());
            return "Paiement via ancien service accepte pour la facture #" + facture.getId();
        }
        return "Paiement refuse par l'ancien service";
    }

    @Override
    public String getNom() {
        return "EXTERNAL";
    }
}
