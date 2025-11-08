package com.parqueadero.gestion.model;

import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "registros_vehiculo")
@Data
public class RegistroVehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    @Size(max = 6)
    private String placa;

    @Column(nullable = false)
    private Integer horaEntrada;

    private Integer horaSalida;

    @Column(nullable = false)
    private String ubicacion;

    @ManyToOne
    @JoinColumn(name = "tipo_vehiculo_id", nullable = false)
    private TipoVehiculo tipoVehiculo;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario registradoPor;
}
