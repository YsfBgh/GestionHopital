package com.hospital.factory;

public class UserFactoryProvider {
    private UserFactoryProvider() {
    }

    public static UserFactory getFactory(String role) {
        return switch (role == null ? "" : role.toUpperCase()) {
            case "ADMIN" -> new AdminFactory();
            case "MEDECIN" -> new MedecinFactory();
            default -> new ReceptionnisteFactory();
        };
    }
}
