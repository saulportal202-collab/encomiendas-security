package com.encomiendas.app.entidades;

import com.encomiendas.app.enums.TipoVehiculo;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String placa;
    private String modelo;
    @Enumerated(EnumType.STRING)
    private TipoVehiculo tipo; // moto, camioneta, etc.

    // 🔁 Relación bidireccional: un vehículo puede transportar muchas encomiendas
    @OneToMany(mappedBy = "vehiculo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Encomienda> encomiendas;
}