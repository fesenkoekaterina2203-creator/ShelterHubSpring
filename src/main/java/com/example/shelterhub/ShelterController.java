package com.example.shelterhub;
import com.example.shelterhub.model.Animal;
import com.example.shelterhub.service.ShelterService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/shelter")
public class ShelterController {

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
}