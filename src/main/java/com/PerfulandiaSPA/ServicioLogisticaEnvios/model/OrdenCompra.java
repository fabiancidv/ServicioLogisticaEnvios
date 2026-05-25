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
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ordenes_compra")
public class OrdenCompra {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "id_proveedor", nullable = false)
    private Long proveedorId;

    @Column(name = "fecha_orden")
    private LocalDateTime fechaOrden;

    @Column(name = "total_estimado", nullable = false)
    private double totalEstimado;

    @Enumerated(EnumType.STRING)
    private EstadoOrden estado;
}
