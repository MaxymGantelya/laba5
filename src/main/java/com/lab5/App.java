package com.lab5;

import com.lab5.models.Product;
import com.lab5.models.User;
import com.lab5.validation.Validator;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("--- ПОЧАТОК ВАЛІДАЦІЇ ---");

        // 1. Створюємо валідні та невалідні об'єкти
        User validUser = new User("Alex", 25, "alex@gmail.com");
        User invalidUser = new User("", 15, null); // Порожнє ім'я, малий вік, null email

        Product invalidProduct = new Product(null, 20000, 150); // Нема назви, ціна > max, знижка > 100

        // 2. Запускаємо перевірку
        checkObject(validUser);
        checkObject(invalidUser);
        checkObject(invalidProduct);
    }

    private static void checkObject(Object obj) {
        System.out.println("\nПеревірка об'єкта класу: " + obj.getClass().getSimpleName());
        try {
            List<String> errors = Validator.validate(obj);
            if (errors.isEmpty()) {
                System.out.println("✅ Об'єкт пройшов валідацію.");
            } else {
                System.out.println("❌ Знайдено порушення:");
                for (String error : errors) {
                    System.out.println("   - " + error);
                }
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }
}