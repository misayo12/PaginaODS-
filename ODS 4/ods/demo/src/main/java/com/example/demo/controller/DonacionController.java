package com.example.demo.controller;

import com.example.demo.model.*;
import com.example.demo.service.DonacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/donaciones")
public class DonacionController {

    @Autowired
    private DonacionService service;

    // 🔥 SOLICITAR APOYO
    @PostMapping("/apoyo")
    public String guardarApoyo(@RequestBody DonacionApoyo apoyo){
        return service.guardarApoyo(apoyo);
    }

    // 🔥 DONAR PRODUCTOS
    @PostMapping("/donar")
    public String guardarDonacion(@RequestBody Donacion donacion){
        return service.guardarDonacion(donacion);
    }

    // 🔥 DONAR DINERO
    @PostMapping("/dinero")
    public String guardarDinero(@RequestBody DonacionDinero dinero){
        return service.guardarDonacionDinero(dinero);
    }
}