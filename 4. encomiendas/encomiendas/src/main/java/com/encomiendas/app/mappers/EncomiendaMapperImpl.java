package com.encomiendas.app.mappers;

import com.encomiendas.app.dtos.ClienteDTO;
import com.encomiendas.app.dtos.EncomiendaDTO;
import com.encomiendas.app.dtos.VehiculoDTO;
import com.encomiendas.app.entidades.Cliente;
import com.encomiendas.app.entidades.Encomienda;
import com.encomiendas.app.entidades.Vehiculo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class EncomiendaMapperImpl {

    // CLIENTE
    public ClienteDTO mapearDeCliente(Cliente cliente) {
        ClienteDTO clienteDTO = new ClienteDTO();
        BeanUtils   .copyProperties(cliente, clienteDTO);
        return clienteDTO;
    }

    public Cliente mapearDeClienteDTO(ClienteDTO clienteDTO) {
        Cliente cliente = new Cliente();
        BeanUtils.copyProperties(clienteDTO, cliente);
        return cliente;
    }
    // VEHICULO
    public VehiculoDTO mapearDeVehiculo(Vehiculo vehiculo) {
        VehiculoDTO vehiculoDTO = new VehiculoDTO();
        BeanUtils.copyProperties(vehiculo, vehiculoDTO);
        return vehiculoDTO;
    }

    public Vehiculo mapearDeVehiculoDTO(VehiculoDTO vehiculoDTO) {
        Vehiculo vehiculo = new Vehiculo();
        BeanUtils.copyProperties(vehiculoDTO, vehiculo);
        return vehiculo;
    }

    // ENCOMIENDA
    public EncomiendaDTO mapearDeEncomienda(Encomienda encomienda) {
        EncomiendaDTO encomiendaDTO = new EncomiendaDTO();
        BeanUtils.copyProperties(encomienda, encomiendaDTO);

        // Relaciones (cliente y vehículo)
        if (encomienda.getCliente() != null) {
            encomiendaDTO.setCliente(mapearDeCliente(encomienda.getCliente()));
        }
        if (encomienda.getVehiculo() != null) {
            encomiendaDTO.setVehiculo(mapearDeVehiculo(encomienda.getVehiculo()));
        }

        return encomiendaDTO;
    }

    public Encomienda mapearDeEncomiendaDTO(EncomiendaDTO encomiendaDTO) {
        Encomienda encomienda = new Encomienda();
        BeanUtils.copyProperties(encomiendaDTO, encomienda);

        if (encomiendaDTO.getCliente() != null) {
            encomienda.setCliente(mapearDeClienteDTO(encomiendaDTO.getCliente()));
        }
        if (encomiendaDTO.getVehiculo() != null) {
            encomienda.setVehiculo(mapearDeVehiculoDTO(encomiendaDTO.getVehiculo()));
        }

        return encomienda;
    }
}
