package com.PerfulandiaSPA.ServicioLogisticaEnvios.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rutas")
public class Ruta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;

    @Column(name = "direccion_destino", nullable = false)
    private String direccionDestino;

    @Column(name = "vehiculo_asignado", nullable = false)
    private String vehiculoAsignado;

    @Column(name = "envio_ordenado", nullable = false)
    private Envio envioOrdenado;

    @Column(name = "distancia_total", nullable = false)
    private double distanciaTotal;
}
