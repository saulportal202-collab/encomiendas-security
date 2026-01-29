package com.encomiendas.app.web;

import com.encomiendas.app.dtos.ClienteDTO;
import com.encomiendas.app.dtos.ClienteEncomiendasDTO;
import com.encomiendas.app.excepciones.ClienteNotFoundException;
import com.encomiendas.app.servicios.EncomiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    @Autowired
    private EncomiendaService encomiendaService;

    // Listar todos los clientes
    @GetMapping
    public List<ClienteDTO> listarClientes() {
        return encomiendaService.listClientes();
    }

    // Obtener datos de un cliente por ID
    @GetMapping("/{id}")
    public ClienteDTO obtenerCliente(@PathVariable Long id) throws ClienteNotFoundException {
        return encomiendaService.getCliente(id);
    }

    // Crear un nuevo cliente
    @PostMapping
    public ClienteDTO guardarCliente(@RequestBody ClienteDTO clienteDTO) {
        return encomiendaService.saveCliente(clienteDTO);
    }

    // Actualizar un cliente existente
    @PutMapping("/{id}")
    public ClienteDTO actualizarCliente(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) {
        clienteDTO.setId(id);
        return encomiendaService.updateCliente(clienteDTO);
    }

    // Eliminar un cliente por ID
    @DeleteMapping("/{id}")
    public void eliminarCliente(@PathVariable Long id) {
        encomiendaService.deleteCliente(id);
    }

    @GetMapping("/search")
    public List<ClienteDTO> buscarClientes(@RequestParam(value = "keyword", defaultValue = "") String keyword){
        return encomiendaService.searchClientes("%"+keyword+"%");
    }

    @GetMapping("/{id}/encomiendas")
    public ResponseEntity<ClienteEncomiendasDTO> getEncomiendasPorCliente(@PathVariable Long id)
            throws ClienteNotFoundException {
        ClienteEncomiendasDTO dto = encomiendaService.getEncomiendasPorCliente(id);
        return ResponseEntity.ok(dto);
    }
}