package com.example.demo.controller;

import com.example.demo.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

  @PostMapping("/login")
public Map<String, String> login(@RequestBody Map<String, String> request)
        throws ExecutionException, InterruptedException {

    String correo = request.get("correo");
    String password = request.get("password");

    String resultado = usuarioService.validarLogin(correo, password);

    if (resultado.startsWith("Login exitoso")) {
        return Map.of("status", "success", "message", resultado);
    } else {
        throw new RuntimeException(resultado);
    }
}
}