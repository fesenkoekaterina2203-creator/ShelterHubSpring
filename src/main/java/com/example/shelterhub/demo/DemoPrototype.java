package com.example.shelterhub.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.UUID;

@Component
@Scope("prototype")
public class DemoPrototype {
    private final String id = UUID.randomUUID().toString();
    public String getId() { return "Prototype: " + id; }
}
