package com.lab5.validation;

import com.lab5.annotations.Range;
import com.lab5.annotations.Required;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validator {

    public static List<String> validate(Object object) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = object.getClass();
        
        // Отримуємо всі поля класу (навіть приватні)
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true); // Дозволяємо доступ до приватних полів
            Object value = field.get(object);

            // 1. Перевірка @Required
            if (field.isAnnotationPresent(Required.class)) {
                Required annotation = field.getAnnotation(Required.class);
                if (value == null || (value instanceof String && ((String) value).isEmpty())) {
                    errors.add("Помилка в полі '" + field.getName() + "': " + annotation.message());
                }
            }

            // 2. Перевірка @Range
            if (field.isAnnotationPresent(Range.class)) {
                Range annotation = field.getAnnotation(Range.class);
                if (value instanceof Number) {
                    double numValue = ((Number) value).doubleValue();
                    if (numValue < annotation.min() || numValue > annotation.max()) {
                        errors.add("Помилка в полі '" + field.getName() + "': " 
                                + annotation.message() 
                                + " (Поточне: " + numValue + ", Очікувалось: [" + annotation.min() + ".." + annotation.max() + "])");
                    }
                }
            }
        }
        return errors;
    }
}