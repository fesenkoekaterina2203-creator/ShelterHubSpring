package com.example.shelterhub.model;

import java.util.UUID;

public class Animal {
    private final UUID id = UUID.randomUUID();
    private final String name;
    private final String type;
    private final String breed;
    private final int age;
    private final String temperament;

    public Animal(String name, String type, String breed, int age, String temperament) {
        this.name = name;
        this.type = type;
        this.breed = breed;
        this.age = age;
        this.temperament = temperament;
    }

    // Геттеры
    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public String getBreed() { return breed; }
    public int getAge() { return age; }
    public String getTemperament() { return temperament; }
}
