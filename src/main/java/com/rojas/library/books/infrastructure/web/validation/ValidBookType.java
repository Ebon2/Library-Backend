package com.rojas.library.books.infrastructure.web.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BookTypeValidator.class)
@Target({ ElementType.FIELD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBookType {

    String message() default "Tipo de libro no permitido. Tipos válidos: PHY, PHYSICAL, PHYSICALBOOK, PHYSICAL_BOOK, DIG, DIGITAL, DIGITALBOOK, DIGITAL_BOOK";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}