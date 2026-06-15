package com.hospital.payment;

import com.hospital.payment.external.AncienServicePaiement;

public class PaymentStrategyFactory {
    private PaymentStrategyFactory() {
    }

    public static PaymentStrategy getStrategy(String mode) {
        return switch (mode == null ? "" : mode.toUpperCase()) {
            case "CARD" -> new CardPayment();
            case "INSURANCE" -> new InsurancePayment();
            case "EXTERNAL" -> new PaymentAdapter(new AncienServicePaiement());
            default -> new CashPayment();
        };
    }
}
