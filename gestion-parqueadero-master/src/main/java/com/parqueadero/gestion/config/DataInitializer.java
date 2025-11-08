package com.parqueadero.gestion.config;

import com.parqueadero.gestion.model.Rol;
import com.parqueadero.gestion.model.TipoVehiculo;
import com.parqueadero.gestion.model.Usuario;
import com.parqueadero.gestion.repository.RolRepository;
import com.parqueadero.gestion.repository.TipoVehiculoRepository;
import com.parqueadero.gestion.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoVehiculoRepository tipoVehiculoRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Crear roles si no existen
        createRoleIfNotFound("ADMINISTRADOR");
        createRoleIfNotFound("ACOMODADOR");
        createRoleIfNotFound("CLIENTE");

        // Crear usuario administrador por defecto
        if (usuarioRepository.findByUsername("admin").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNombre("Administrador");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("ADMINISTRADOR").get());
            admin.setRoles(roles);

            usuarioRepository.save(admin);
        }

        // Crear usuario acomodador por defecto
        if (usuarioRepository.findByUsername("acomodador").isEmpty()) {
            Usuario acomodador = new Usuario();
            acomodador.setUsername("acomodador");
            acomodador.setPassword(passwordEncoder.encode("acomodador123"));
            acomodador.setNombre("Acomodador");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("ACOMODADOR").get());
            acomodador.setRoles(roles);

            usuarioRepository.save(acomodador);
        }

        // Crear usuario cliente por defecto
        if (usuarioRepository.findByUsername("cliente").isEmpty()) {
            Usuario cliente = new Usuario();
            cliente.setUsername("cliente");
            cliente.setPassword(passwordEncoder.encode("cliente123"));
            cliente.setNombre("Cliente");

            Set<Rol> roles = new HashSet<>();
            roles.add(rolRepository.findByNombre("CLIENTE").get());
            cliente.setRoles(roles);

            usuarioRepository.save(cliente);
        }

        // Crear tipos de vehículo por defecto
        if (tipoVehiculoRepository.count() == 0) {
            TipoVehiculo automovil = new TipoVehiculo();
            automovil.setNombre("Automóvil");
            automovil.setDescripcion("Vehículo de cuatro ruedas para transporte personal");
            tipoVehiculoRepository.save(automovil);

            TipoVehiculo motocicleta = new TipoVehiculo();
            motocicleta.setNombre("Motocicleta");
            motocicleta.setDescripcion("Vehículo de dos ruedas");
            tipoVehiculoRepository.save(motocicleta);

            TipoVehiculo camioneta = new TipoVehiculo();
            camioneta.setNombre("Camioneta");
            camioneta.setDescripcion("Vehículo de cuatro ruedas más grande que un automóvil");
            tipoVehiculoRepository.save(camioneta);
        }
    }

    private void createRoleIfNotFound(String roleName) {
        if (rolRepository.findByNombre(roleName).isEmpty()) {
            Rol rol = new Rol();
            rol.setNombre(roleName);
            rolRepository.save(rol);
        }
    }
}

