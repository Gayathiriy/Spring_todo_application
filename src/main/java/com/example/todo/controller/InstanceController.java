package com.example.todo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;

@RestController
public class InstanceController {
    @Value("${app.instance-id:LOCAL}")
    private String instanceId;

    @GetMapping("/instance")
    public String getInstance() {
        return "Request handles by instance: " + instanceId;
}
}
