package com.encomiendas.app.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReporteDTO {
    private long totalEncomiendas;
    private double pesoPromedio;
    private double costoTotalEstimado;
    private long totalClientes;
    private long totalVehiculos;
}