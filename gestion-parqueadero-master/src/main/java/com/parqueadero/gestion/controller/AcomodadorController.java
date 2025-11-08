package com.parqueadero.gestion.controller;

import com.parqueadero.gestion.model.RegistroVehiculo;
import com.parqueadero.gestion.service.RegistroVehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/acomodador")
public class AcomodadorController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @GetMapping
    public String panelAcomodador(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarVehiculosEnParqueadero());
        return "acomodador/panel";
    }

    @GetMapping("/actualizar-ubicacion/{id}")
    public String actualizarUbicacionForm(@PathVariable Long id, Model model) {
        Optional<RegistroVehiculo> registro = registroVehiculoService.buscarPorId(id);
        if (registro.isPresent()) {
            model.addAttribute("registro", registro.get());
            return "acomodador/actualizar-ubicacion";
        }
        return "redirect:/acomodador";
    }

    @PostMapping("/actualizar-ubicacion")
    public String actualizarUbicacion(@RequestParam Long id, @RequestParam String ubicacion) {
        registroVehiculoService.actualizarUbicacion(id, ubicacion);
        return "redirect:/acomodador";
    }
}

