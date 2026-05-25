package com.PerfulandiaSPA.ServicioLogisticaEnvios.model;

import java.time.LocalDateTime;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "envios")
public class Envio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "pedido_id")
    private Long pedidoId;

    @Column(nullable = false, name = "cliente_id")
    private Long clienteId;

    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;

    @Column(name = "guia_seguimiento")
    private String guiaSeguimiento;

    @Column(nullable = false, name = "direccion_destino")
    private String direccionDestino;

    @Column(nullable = false, name = "tipo_envio")
    private String tipoEnvio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoEnvio estado;
}
