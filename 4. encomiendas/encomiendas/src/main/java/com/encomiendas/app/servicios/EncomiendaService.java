package com.encomiendas.app.servicios;

import com.encomiendas.app.dtos.*;
import com.encomiendas.app.excepciones.ClienteNotFoundException;
import com.encomiendas.app.excepciones.EncomiendaNotFoundException;
import com.encomiendas.app.excepciones.VehiculoNotFoundException;

import java.time.LocalDate;
import java.util.List;

public interface EncomiendaService {
    //CLIENTE
    ClienteDTO saveCliente(ClienteDTO clienteDTO);
    ClienteDTO getCliente(Long id) throws ClienteNotFoundException;
    ClienteDTO updateCliente(ClienteDTO clienteDTO);
    List<ClienteDTO> searchClientes(String keyword);
    void deleteCliente(Long id);
    List<ClienteDTO> listClientes();
    ClienteEncomiendasDTO getEncomiendasPorCliente(Long clienteId) throws ClienteNotFoundException;

    //VEHÍCULO
    VehiculoDTO saveVehiculo(VehiculoDTO vehiculoDTO);
    VehiculoDTO getVehiculo(Long id) throws VehiculoNotFoundException;
    VehiculoDTO updateVehiculo(VehiculoDTO vehiculoDTO);
    void deleteVehiculo(Long id);
    List<VehiculoDTO> listVehiculos();
    VehiculoEncomiendaDTO getEncomiendasPorVehiculo(Long venhiculoId) throws VehiculoNotFoundException;

    // ENCOMIENDA
    EncomiendaDTO saveEncomienda(EncomiendaDTO encomiendaDTO);
    EncomiendaDTO getEncomienda(Long id) throws EncomiendaNotFoundException;
    EncomiendaDTO updateEncomienda(EncomiendaDTO encomiendaDTO);
    void deleteEncomienda(Long id);
    List<EncomiendaDTO> listEncomiendas();


    double calcularCostoEnvio(double peso, String origen, String destino);
    List<EncomiendaDTO> listarEncomiendasPorFecha(LocalDate fechaInicio, LocalDate fechaFin);
    ReporteDTO generarReporteGeneral();
}