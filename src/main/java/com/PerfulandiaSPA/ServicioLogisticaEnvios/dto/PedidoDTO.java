package com.PerfulandiaSPA.ServicioLogisticaEnvios.dto;

import lombok.Data;

@Data
public class PedidoDTO {
    private Long id;
    private Long clienteId;
    private String direccion;
    private String tipoEnvio;
}
