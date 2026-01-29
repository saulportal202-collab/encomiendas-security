package com.encomiendas.app.dtos;

import com.encomiendas.app.enums.TipoVehiculo;
import lombok.Data;

@Data
public class VehiculoDTO {
    private Long id;
    private String placa;
    private String modelo;
    private TipoVehiculo tipo;
}