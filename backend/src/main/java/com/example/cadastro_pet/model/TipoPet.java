package com.example.cadastro_pet.model;

import com.fasterxml.jackson.annotation.JsonCreator;

import java.text.Normalizer;
import java.util.Locale;

public enum TipoPet {
    CACHORRO,
    GATO;


    @JsonCreator
    public static TipoPet fromString(String value) {
        if (value == null || value.isBlank()) {
            return null;
        }
        return switch (value.trim().toUpperCase(Locale.ROOT)) {
            case "CACHORRO" -> CACHORRO;
            case "GATO" -> GATO;
            default -> throw new IllegalArgumentException("Sexo inválido. Use CACHORRO ou GATO.");
        };
    }

}
