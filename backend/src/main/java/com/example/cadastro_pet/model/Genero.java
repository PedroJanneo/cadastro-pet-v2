package com.example.cadastro_pet.model;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.text.Normalizer;
import java.util.Locale;


public enum Genero {
    MACHO,
    FEMEA;

    @JsonCreator
    public static Genero fromString(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return switch (value.trim().toUpperCase(Locale.ROOT)) {
            case "MACHO" -> MACHO;
            case "FEMEA", "FÊMEA" -> FEMEA;
            default -> throw new IllegalArgumentException("Sexo inválido. Use Macho ou Femea.");
        };

    }
}
