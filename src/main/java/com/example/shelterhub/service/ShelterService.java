package com.example.shelterhub.service;

import com.example.shelterhub.model.Animal;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;
import java.util.*;

@Service
public class ShelterService {
    private List<Animal> animals = new ArrayList<>();
    private Map<UUID, Animal> animalsById = new HashMap<>();

    // Тестовые данные (как в main)
    public ShelterService() {
        addAnimal(new Animal("Рекс", "Собака", "Овчарка", 2, "дружелюбный"));
        addAnimal(new Animal("Бим", "Кот", "Британец", 1, "спокойный"));
        addAnimal(new Animal("Мурка", "Кот", "Шотландец", 4, "игривый"));
        addAnimal(new Animal("Шарик", "Собака", "Дворняга", 5, "спокойный"));
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
        animalsById.put(animal.getId(), animal);
    }

    public Animal findById(UUID id) {
        return animalsById.get(id);
    }

    public List<Animal> getAllAnimals() {
        return new ArrayList<>(animals);
    }

    public List<Animal> findKidsFriendly() {
        return animals.stream()
                .filter(a -> a.getTemperament().toLowerCase().contains("дружелюбный") ||
                        a.getTemperament().toLowerCase().contains("спокойный"))
                .filter(a -> a.getAge() < 3)
                .collect(Collectors.toList());
    }

    public List<Animal> findByMaxAge(int maxAge) {
        return animals.stream()
                .filter(a -> a.getAge() <= maxAge)
                .collect(Collectors.toList());
    }

    public int getTotalCount() {
        return animals.size();
    }
}
