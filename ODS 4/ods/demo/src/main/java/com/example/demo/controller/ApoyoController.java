package com.example.demo.controller;

import com.example.demo.model.Apoyo;
import com.example.demo.service.ApoyoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class ApoyoController {

    @Autowired
    private ApoyoService service;

    @PostMapping("/apoyo")
    public String guardarApoyo(@RequestBody Apoyo apoyo) {
        return service.guardarApoyo(apoyo);
    }
}