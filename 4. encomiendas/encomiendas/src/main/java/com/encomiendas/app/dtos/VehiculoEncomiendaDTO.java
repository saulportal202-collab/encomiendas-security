package com.encomiendas.app.dtos;

import lombok.Data;

import java.util.List;

@Data
public class VehiculoEncomiendaDTO {
    private VehiculoDTO vehiculo;
    private List<EncomiendaDTO> encomiendas;
}