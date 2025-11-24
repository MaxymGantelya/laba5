package com.lab5.models;

import com.lab5.annotations.Range;
import com.lab5.annotations.Required;

public class User {
    
    @Required(message = "Ім'я користувача не може бути порожнім")
    private String username;

    @Range(min = 18, max = 120, message = "Вік має бути від 18 до 120 років")
    private int age;

    @Required // Використає повідомлення за замовчуванням
    private String email;

    public User(String username, int age, String email) {
        this.username = username;
        this.age = age;
        this.email = email;
    }
}