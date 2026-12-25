package com.example.demo_rfc;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SaludoController {

    @GetMapping("/saludo")
    public String saludar() {
        return "Hola, servicio activo en producción";
    }
    
    @GetMapping("/estado")
    public Map<String, String> obtenerEstado() {
        return Map.of(
            "estado", "OK",
            "version", "1.1.0"
        );
    }
}
