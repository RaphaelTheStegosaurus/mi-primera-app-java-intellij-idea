package com.raphaelalbertothestegosaurus.mi_primera_app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    @GetMapping("/saludo")
    public String hola(@RequestParam(value = "nombre", defaultValue = "Mundo") String nombre) {
        return "¡Hola " + nombre + "! Esta es mi primera API con Spring Boot";
    }
}