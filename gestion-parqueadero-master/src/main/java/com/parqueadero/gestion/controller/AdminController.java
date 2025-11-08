package com.parqueadero.gestion.controller;

import com.parqueadero.gestion.model.RegistroVehiculo;
import com.parqueadero.gestion.model.TipoVehiculo;
import com.parqueadero.gestion.model.Usuario;
import com.parqueadero.gestion.service.RegistroVehiculoService;
import com.parqueadero.gestion.service.TipoVehiculoService;
import com.parqueadero.gestion.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private RegistroVehiculoService registroVehiculoService;

    @Autowired
    private TipoVehiculoService tipoVehiculoService;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping
    public String panelAdmin(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "admin/panel";
    }

    @GetMapping("/registros")
    public String listarRegistros(Model model) {
        model.addAttribute("registros", registroVehiculoService.listarTodos());
        return "admin/registros";
    }

    @GetMapping("/registros/nuevo")
    public String nuevoRegistroForm(Model model) {
        model.addAttribute("registro", new RegistroVehiculo());
        model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
        return "admin/registro-form";
    }

    @PostMapping("/registros/guardar")
    public String guardarRegistro(@Valid @ModelAttribute("registro") RegistroVehiculo registro,
                                  BindingResult result,
                                  Authentication authentication,
                                  Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
            return "admin/registro-form";
        }

        // Obtener el usuario actual
        String username = authentication.getName();
        Optional<Usuario> usuario = usuarioService.buscarPorUsername(username);

        if (usuario.isPresent()) {
            registro.setRegistradoPor(usuario.get());
            registroVehiculoService.guardar(registro);
            return "redirect:/admin/registros";
        } else {
            return "error";
        }
    }

    @GetMapping("/registros/editar/{id}")
    public String editarRegistroForm(@PathVariable Long id, Model model) {
        Optional<RegistroVehiculo> registro = registroVehiculoService.buscarPorId(id);
        if (registro.isPresent()) {
            model.addAttribute("registro", registro.get());
            model.addAttribute("tiposVehiculo", tipoVehiculoService.listarTodos());
            return "admin/registro-form";
        }
        return "redirect:/admin/registros";
    }

    @GetMapping("/registros/eliminar/{id}")
    public String eliminarRegistro(@PathVariable Long id) {
        registroVehiculoService.eliminar(id);
        return "redirect:/admin/registros";
    }

    @GetMapping("/tipos-vehiculo")
    public String listarTiposVehiculo(Model model) {
        model.addAttribute("tipos", tipoVehiculoService.listarTodos());
        return "admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/nuevo")
    public String nuevoTipoVehiculoForm(Model model) {
        model.addAttribute("tipo", new TipoVehiculo());
        return "admin/tipo-vehiculo-form";
    }

    @PostMapping("/tipos-vehiculo/guardar")
    public String guardarTipoVehiculo(@Valid @ModelAttribute("tipo") TipoVehiculo tipo,
                                      BindingResult result) {
        if (result.hasErrors()) {
            return "admin/tipo-vehiculo-form";
        }

        tipoVehiculoService.guardar(tipo);
        return "redirect:/admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/editar/{id}")
    public String editarTipoVehiculoForm(@PathVariable Long id, Model model) {
        Optional<TipoVehiculo> tipo = tipoVehiculoService.buscarPorId(id);
        if (tipo.isPresent()) {
            model.addAttribute("tipo", tipo.get());
            return "admin/tipo-vehiculo-form";
        }
        return "redirect:/admin/tipos-vehiculo";
    }

    @GetMapping("/tipos-vehiculo/eliminar/{id}")
    public String eliminarTipoVehiculo(@PathVariable Long id) {
        tipoVehiculoService.eliminar(id);
        return "redirect:/admin/tipos-vehiculo";
    }
}
