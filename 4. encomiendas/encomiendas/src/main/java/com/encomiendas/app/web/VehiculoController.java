package com.encomiendas.app.web;

import com.encomiendas.app.dtos.VehiculoDTO;
import com.encomiendas.app.dtos.VehiculoEncomiendaDTO;
import com.encomiendas.app.excepciones.VehiculoNotFoundException;
import com.encomiendas.app.servicios.EncomiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehiculos")
public class VehiculoController {

    @Autowired
    private EncomiendaService encomiendaService;

    // Listar todos los vehículos
    @GetMapping
    public List<VehiculoDTO> listarVehiculos() {
        return encomiendaService.listVehiculos();
    }

    // Obtener un vehículo por ID
    @GetMapping("/{id}")
    public VehiculoDTO obtenerVehiculo(@PathVariable Long id) throws VehiculoNotFoundException {
        return encomiendaService.getVehiculo(id);
    }

    // Crear un nuevo vehículo
    @PostMapping
    public VehiculoDTO guardarVehiculo(@RequestBody VehiculoDTO vehiculoDTO) {
        return encomiendaService.saveVehiculo(vehiculoDTO);
    }

    // Actualizar un vehículo existente
    @PutMapping("/{id}")
    public VehiculoDTO actualizarVehiculo(@PathVariable Long id, @RequestBody VehiculoDTO vehiculoDTO) {
        vehiculoDTO.setId(id);
        return encomiendaService.updateVehiculo(vehiculoDTO);
    }

    // Eliminar un vehículo por ID
    @DeleteMapping("/{id}")
    public void eliminarVehiculo(@PathVariable Long id) {
        encomiendaService.deleteVehiculo(id);
    }

    @GetMapping("/{id}/encomiendas")
    public ResponseEntity<VehiculoEncomiendaDTO> getEncomiendasPorVehiculo(@PathVariable Long id)
            throws VehiculoNotFoundException {
        VehiculoEncomiendaDTO dto = encomiendaService.getEncomiendasPorVehiculo(id);
        return ResponseEntity.ok(dto);
    }
}
