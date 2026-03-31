package com.example.shelterhub.demo;
import org.springframework.stereotype.Component;
import  java.util.UUID;
@Component public class DemoSingleton {
    private final String id = UUID.randomUUID().toString();
    public String getId() { return "Singleton: " + id; }
}
