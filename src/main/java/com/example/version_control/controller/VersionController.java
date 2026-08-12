package com.example.version_control.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class VersionController {
    @GetMapping
    public String saludo(){
        return "Hola a todos - correccion bug 1.1.1";
    }
//xd
    @PostMapping
    public String despedida() {
        return "adios 1.1.0";
    }

    @GetMapping
    public String pregunta() {
        return "¿que pasa hermano?";
    }
}
