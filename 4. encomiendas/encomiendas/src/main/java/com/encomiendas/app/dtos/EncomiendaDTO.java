package com.encomiendas.app.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class EncomiendaDTO {
    private Long id;
    private String descripcion;
    private Double peso;
    private String origen;
    private String destino;
    private LocalDate fechaEnvio;
    private LocalDate fechaEntrega;
    private ClienteDTO cliente;
    private VehiculoDTO vehiculo;
}