package com.encomiendas.app.servicios.impl;

import com.encomiendas.app.dtos.*;
import com.encomiendas.app.entidades.Cliente;
import com.encomiendas.app.entidades.Encomienda;
import com.encomiendas.app.entidades.Vehiculo;
import com.encomiendas.app.excepciones.ClienteNotFoundException;
import com.encomiendas.app.excepciones.EncomiendaNotFoundException;
import com.encomiendas.app.excepciones.VehiculoNotFoundException;
import com.encomiendas.app.mappers.EncomiendaMapperImpl;
import com.encomiendas.app.repositorios.ClienteRepository;
import com.encomiendas.app.repositorios.EncomiendaRepository;
import com.encomiendas.app.repositorios.VehiculoRepository;
import com.encomiendas.app.servicios.EncomiendaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
@Slf4j
public class EncomiendaServiceImpl implements EncomiendaService {
    @Autowired
    ClienteRepository clienteRepository;
    @Autowired
    VehiculoRepository vehiculoRepository;
    @Autowired
    EncomiendaRepository encomiendaRepository;
    @Autowired
    EncomiendaMapperImpl mapper;


    @Override
    public ClienteDTO saveCliente(ClienteDTO clienteDTO) {
        log.info("Guardando un nuevo Cliente...");
        Cliente cliente = mapper.mapearDeClienteDTO(clienteDTO);
        Cliente clienteBD = clienteRepository.save(cliente);
        return mapper.mapearDeCliente(clienteBD);
    }

    @Override
    public ClienteDTO getCliente(Long id) throws ClienteNotFoundException {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado"));
        return mapper.mapearDeCliente(cliente);
    }

    @Override
    public ClienteEncomiendasDTO getEncomiendasPorCliente(Long clienteId) throws ClienteNotFoundException {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado con ID: " + clienteId));

        ClienteEncomiendasDTO dto = new ClienteEncomiendasDTO();

        ClienteDTO clienteDTO = new ClienteDTO();
        BeanUtils.copyProperties(cliente, clienteDTO);

        List<EncomiendaDTO> encomiendasDTO = cliente.getEncomiendas().stream()
                .map(encomienda -> {
                    EncomiendaDTO eDTO = new EncomiendaDTO();
                    BeanUtils.copyProperties(encomienda, eDTO);
                    // Solo incluimos datos del vehículo si existe
                    if (encomienda.getVehiculo() != null) {
                        VehiculoDTO vDTO = new VehiculoDTO();
                        vDTO.setId(encomienda.getVehiculo().getId());
                        vDTO.setPlaca(encomienda.getVehiculo().getPlaca());
                        vDTO.setModelo(encomienda.getVehiculo().getModelo());
                        vDTO.setTipo(encomienda.getVehiculo().getTipo());
                        eDTO.setVehiculo(vDTO);
                    }
                    return eDTO;
                }).toList();

        dto.setCliente(clienteDTO);
        dto.setEncomiendas(encomiendasDTO);
        return dto;
    }


    @Override
    public ClienteDTO updateCliente(ClienteDTO clienteDTO) {
        log.info("Actualizando cliente");
        Cliente cliente = mapper.mapearDeClienteDTO(clienteDTO);
        Cliente clienteBD = clienteRepository.save(cliente);
        return mapper.mapearDeCliente(clienteBD);
    }


    @Override
    public List<ClienteDTO> searchClientes(String keyword) {
        List<Cliente> clientes = clienteRepository.searchClientes(keyword);
        List<ClienteDTO> clienteDTOS = clientes.stream().map(cliente ->
                mapper.mapearDeCliente(cliente)).collect(Collectors.toList());
        return clienteDTOS;
    }

    @Override
    public void deleteCliente(Long id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public List<ClienteDTO> listClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(mapper::mapearDeCliente)
                .collect(Collectors.toList());
    }

    // VEHÍCULO

    @Override
    public VehiculoDTO saveVehiculo(VehiculoDTO vehiculoDTO) {
        Vehiculo vehiculo = mapper.mapearDeVehiculoDTO(vehiculoDTO);
        Vehiculo saved = vehiculoRepository.save(vehiculo);
        return mapper.mapearDeVehiculo(saved);
    }

    @Override
    public VehiculoDTO getVehiculo(Long id) throws VehiculoNotFoundException {
        Vehiculo vehiculo = vehiculoRepository.findById(id)
                .orElseThrow(() -> new VehiculoNotFoundException("Vehículo no encontrado"));
        return mapper.mapearDeVehiculo(vehiculo);
    }

    @Override
    public VehiculoEncomiendaDTO getEncomiendasPorVehiculo(Long vehiculoId) throws VehiculoNotFoundException {
        Vehiculo vehiculo = vehiculoRepository.findById(vehiculoId)
                .orElseThrow(() -> new VehiculoNotFoundException("Vehiculo no encontrado con ID: " + vehiculoId));

        VehiculoEncomiendaDTO dto = new VehiculoEncomiendaDTO();

        VehiculoDTO vehiculoDTO = new VehiculoDTO();
        BeanUtils.copyProperties(vehiculo, vehiculoDTO);

        List<EncomiendaDTO> encomiendasDTO = vehiculo.getEncomiendas().stream()
                .map(encomienda -> {
                    EncomiendaDTO eDTO = new EncomiendaDTO();
                    BeanUtils.copyProperties(encomienda, eDTO);
                    // Solo incluimos datos del vehículo si existe
                    if (encomienda.getCliente() != null) {
                        ClienteDTO cDTO = new ClienteDTO();
                        cDTO.setId(encomienda.getCliente().getId());
                        cDTO.setNombres(encomienda.getCliente().getNombres());
                        cDTO.setApellidos(encomienda.getCliente().getApellidos());
                        cDTO.setDni(encomienda.getCliente().getDni());
                        cDTO.setTelefono(encomienda.getCliente().getTelefono());
                        eDTO.setCliente(cDTO);
                    }
                    return eDTO;
                }).toList();

        dto.setVehiculo(vehiculoDTO);
        dto.setEncomiendas(encomiendasDTO);
        return dto;
    }

    @Override
    public VehiculoDTO updateVehiculo(VehiculoDTO vehiculoDTO) {
        Vehiculo vehiculo = mapper.mapearDeVehiculoDTO(vehiculoDTO);
        Vehiculo updated = vehiculoRepository.save(vehiculo);
        return mapper.mapearDeVehiculo(updated);
    }

    @Override
    public void deleteVehiculo(Long id) {
        vehiculoRepository.deleteById(id);
    }

    @Override
    public List<VehiculoDTO> listVehiculos() {
        return vehiculoRepository.findAll()
                .stream()
                .map(mapper::mapearDeVehiculo)
                .collect(Collectors.toList());
    }

    // ENCOMIENDA

    @Override
    public EncomiendaDTO saveEncomienda(EncomiendaDTO encomiendaDTO) {
        try {
            log.info("Guardando encomienda con cliente y vehículo...");

            Encomienda encomienda = mapper.mapearDeEncomiendaDTO(encomiendaDTO);

            if (encomiendaDTO.getCliente() != null && encomiendaDTO.getCliente().getId() != null) {
                Cliente cliente = clienteRepository.findById(encomiendaDTO.getCliente().getId())
                        .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado"));
                encomienda.setCliente(cliente);
            }

            if (encomiendaDTO.getVehiculo() != null && encomiendaDTO.getVehiculo().getId() != null) {
                Vehiculo vehiculo = vehiculoRepository.findById(encomiendaDTO.getVehiculo().getId())
                        .orElseThrow(() -> new VehiculoNotFoundException("Vehículo no encontrado"));
                encomienda.setVehiculo(vehiculo);
            }

            Encomienda saved = encomiendaRepository.save(encomienda);
            return mapper.mapearDeEncomienda(saved);

        } catch (ClienteNotFoundException | VehiculoNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public EncomiendaDTO getEncomienda(Long id) throws EncomiendaNotFoundException {
        Encomienda encomienda = encomiendaRepository.findById(id)
                .orElseThrow(() -> new EncomiendaNotFoundException("Encomienda no encontrada"));
        return mapper.mapearDeEncomienda(encomienda);
    }

    @Override
    public EncomiendaDTO updateEncomienda(EncomiendaDTO encomiendaDTO) {
        Encomienda encomienda = mapper.mapearDeEncomiendaDTO(encomiendaDTO);
        Encomienda updated = encomiendaRepository.save(encomienda);
        return mapper.mapearDeEncomienda(updated);
    }

    @Override
    public void deleteEncomienda(Long id) {
        encomiendaRepository.deleteById(id);
    }

    @Override
    public List<EncomiendaDTO> listEncomiendas() {
        return encomiendaRepository.findAll()
                .stream()
                .map(mapper::mapearDeEncomienda)
                .collect(Collectors.toList());
    }


    //Calcular el costo de envio de una encomienda
    @Override
    public double calcularCostoEnvio(double peso, String origen, String destino) {
        double base = 10.0;
        double costoPeso = peso * 2.5;
        double costoDistancia = calcularDistancia(origen, destino) * 0.8;
        return base + costoPeso + costoDistancia;
    }

    // Método auxiliar
    private double calcularDistancia(String origen, String destino) {
        // Simulamosc con una lógica simple.
        if (origen.equalsIgnoreCase(destino)) return 0;
        return 200; // km aproximados por defecto
    }

    //Lista todas las fechas en el intervalo dado
    @Override
    public List<EncomiendaDTO> listarEncomiendasPorFecha(LocalDate fechaInicio, LocalDate fechaFin) {
        return encomiendaRepository.findAll().stream()
                .filter(e -> {
                    LocalDate fecha = e.getFechaEnvio();
                    return fecha != null && !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFin);
                })
                .map(mapper::mapearDeEncomienda)
                .collect(Collectors.toList());
    }

    //Cuantas encomiendas hay,cuantos vehiculos y clientes registrados en general.
    @Override
    public ReporteDTO generarReporteGeneral() {
        List<Encomienda> encomiendas = encomiendaRepository.findAll();

        long totalEncomiendas = encomiendas.size();
        double pesoPromedio = encomiendas.stream().mapToDouble(Encomienda::getPeso).average().orElse(0);
        double costoTotalEstimado = encomiendas.stream()
                .mapToDouble(e -> calcularCostoEnvio(e.getPeso(), e.getOrigen(), e.getDestino()))
                .sum();

        long totalClientes = clienteRepository.count();
        long totalVehiculos = vehiculoRepository.count();

        return new ReporteDTO(totalEncomiendas, pesoPromedio, costoTotalEstimado, totalClientes, totalVehiculos);
    }
}
