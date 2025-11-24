package com.lab5.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Анотація для позначення обов'язкових полів.
 * RetentionPolicy.RUNTIME - доступна під час виконання через рефлексію.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface Required {
    // Параметр за замовчуванням
    String message() default "Поле є обов'язковим для заповнення";
}