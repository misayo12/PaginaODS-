package com.example.demo.controller;

import com.example.demo.model.Inscripcion;
import com.example.demo.service.InscripcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class InscripcionController {

    @Autowired
    private InscripcionService service;

    @PostMapping("/inscripciones")
    public String guardarInscripcion(@RequestBody Inscripcion inscripcion) {
        return service.guardarInscripcion(inscripcion);
    }
}