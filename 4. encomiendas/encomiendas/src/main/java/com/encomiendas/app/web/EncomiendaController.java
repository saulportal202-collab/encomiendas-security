package com.encomiendas.app.web;
import com.encomiendas.app.dtos.EncomiendaDTO;
import com.encomiendas.app.dtos.ReporteDTO;
import com.encomiendas.app.excepciones.ClienteNotFoundException;
import com.encomiendas.app.excepciones.EncomiendaNotFoundException;
import com.encomiendas.app.excepciones.VehiculoNotFoundException;
import com.encomiendas.app.servicios.EncomiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/encomiendas")
public class EncomiendaController {

    @Autowired
    private EncomiendaService encomiendaService;

    // Listar todas las encomiendas
    @GetMapping
    public List<EncomiendaDTO> listarEncomiendas() {
        return encomiendaService.listEncomiendas();
    }

    // Obtener una encomienda por ID
    @GetMapping("/{id}")
    public EncomiendaDTO obtenerEncomienda(@PathVariable Long id) throws EncomiendaNotFoundException {
        return encomiendaService.getEncomienda(id);
    }

    // Crear una nueva encomienda
    @PostMapping
    public EncomiendaDTO crearEncomienda(@RequestBody EncomiendaDTO encomiendaDTO) throws ClienteNotFoundException, VehiculoNotFoundException {
        return encomiendaService.saveEncomienda(encomiendaDTO);
    }

    // Actualizar una encomienda existente
    @PutMapping("/{id}")
    public EncomiendaDTO actualizarEncomienda(@PathVariable Long id, @RequestBody EncomiendaDTO encomiendaDTO)
            throws ClienteNotFoundException, VehiculoNotFoundException, EncomiendaNotFoundException {
        encomiendaDTO.setId(id);
        return encomiendaService.updateEncomienda(encomiendaDTO);
    }

    // Eliminar una encomienda por ID
    @DeleteMapping("/{id}")
    public void eliminarEncomienda(@PathVariable Long id) throws EncomiendaNotFoundException {
        encomiendaService.deleteEncomienda(id);
    }

    @GetMapping("/calcular-costo")
    public double calcularCostoEnvio(
            @RequestParam double peso,
            @RequestParam String origen,
            @RequestParam String destino) {
        return encomiendaService.calcularCostoEnvio(peso, origen, destino);
    }

    @GetMapping("/reporte-general")
    public ReporteDTO generarReporteGeneral() {
        return encomiendaService.generarReporteGeneral();
    }

    @GetMapping("/por-fecha")
    public List<EncomiendaDTO> listarEncomiendasPorFecha(
            @RequestParam String inicio,
            @RequestParam String fin) {
        return encomiendaService.listarEncomiendasPorFecha(
                java.time.LocalDate.parse(inicio),
                java.time.LocalDate.parse(fin)
        );
    }
}