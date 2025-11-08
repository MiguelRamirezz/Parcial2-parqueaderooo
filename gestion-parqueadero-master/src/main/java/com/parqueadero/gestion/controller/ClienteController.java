package com.parqueadero.gestion.controller;

import com.parqueadero.gestion.service.RegistroVehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @GetMapping
    public String panelCliente(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "cliente/panel";
    }

    @GetMapping("/buscar")
    public String buscarVehiculo() {
        return "cliente/buscar";
    }

    @PostMapping("/buscar")
    public String buscarVehiculoPorPlaca(@RequestParam String placa, Model model) {
        model.addAttribute("registros", registroVehiculoService.buscarPorPlaca(placa));
        return "cliente/resultados";
    }
}

