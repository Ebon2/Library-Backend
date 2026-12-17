package com.rojas.library.books.infrastructure.web.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Collection;
import java.util.Set;

public class BookTypeValidator implements ConstraintValidator<ValidBookType, Object> {

    private static final Set<String> ALLOWED_TYPES = Set.of(
            "PHY", "PHYSICAL", "PHYSICALBOOK", "PHYSICAL_BOOK",
            "DIG", "DIGITAL", "DIGITALBOOK", "DIGITAL_BOOK"
    );

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        switch (value) {
            case null -> {
                return true;
            }


            // Caso 1: String individual
            case String str -> {
                return validateSingleString(str);
            }


            // Caso 2: Varargs o Arreglo (String[])
            case String[] array -> {
                for (String str : array) {
                    if (!validateSingleString(str)) return false;
                }
                return true;
            }


            // Caso 3: Colecciones (List<String>)
            case Collection<?> collection -> {
                for (Object item : collection) {
                    if (item instanceof String str && !validateSingleString(str)) {
                        return false;
                    }
                }
                return true;
            }
            default -> {
            }
        }

        return false;
    }

    private boolean validateSingleString(String str) {
        if (str == null || str.isBlank()) return true;
        String normalized = str.replaceAll("[\\[\\]\"\\s]", "").toUpperCase();
        return ALLOWED_TYPES.contains(normalized);
    }
}