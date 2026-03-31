package com.example.shelterhub;
import com.example.shelterhub.demo.DemoPrototype;
import com.example.shelterhub.demo.DemoSingleton;
import com.example.shelterhub.model.Animal;
import com.example.shelterhub.service.ShelterService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;


@RestController
@RequestMapping("/api/shelter")

public class ShelterController {
    @Autowired private DemoSingleton singleton;
    @Autowired private DemoPrototype prototype1, prototype2;


    private final ShelterService service;

    public ShelterController(ShelterService service) {
        this.service = service;
    }

    @GetMapping("/animals")
    public List<Animal> getAllAnimals() {
        return service.getAllAnimals();
    }

    @GetMapping("/kids-friendly")
    public List<Animal> getKidsFriendly() {
        return service.findKidsFriendly();
    }

    @GetMapping("/max-age/{age}")
    public List<Animal> getByMaxAge(@PathVariable int age) {
        return service.findByMaxAge(age);
    }

    @GetMapping("/count")
    public int getCount() {
        return service.getTotalCount();
    }
    @GetMapping("/scopes")
    public String testScopes() {
        return singleton.getId() + "\n" +
                prototype1.getId() + "\n" +
                prototype2.getId();  // session.getId(); ← УДАЛИ!
    }

}