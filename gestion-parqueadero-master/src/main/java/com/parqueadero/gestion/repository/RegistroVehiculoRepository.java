package com.parqueadero.gestion.repository;

import com.parqueadero.gestion.model.RegistroVehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroVehiculoRepository extends JpaRepository<RegistroVehiculo, Long> {
    List<RegistroVehiculo> findByHoraSalidaIsNull();
    List<RegistroVehiculo> findByPlaca(String placa);
}
