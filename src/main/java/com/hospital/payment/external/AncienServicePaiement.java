package com.hospital.payment.external;

import java.math.BigDecimal;

public class AncienServicePaiement {
    public boolean reglerMontant(BigDecimal montant, String reference) {
        return montant != null && montant.signum() > 0 && reference != null && !reference.trim().isEmpty();
    }
}
