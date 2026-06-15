package com.hospital.payment;

import com.hospital.model.Facture;

public interface PaymentStrategy {
    String payer(Facture facture);

    String getNom();
}
