package com.encomiendas.app.dtos;

import lombok.Data;
import java.util.List;

@Data
public class ClienteEncomiendasDTO {
    private ClienteDTO cliente;
    private List<EncomiendaDTO> encomiendas;
}