package com.PerfulandiaSPA.ServicioLogisticaEnvios.request;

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
@Table(name = "reabastecimiento_request")
public class ReabastecimientoRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long stockId;

    @Column(nullable = false)
    private int cantidad;

    public ReabastecimientoRequest(Long stockId, int cantidad){
        this.stockId = stockId;
        this.cantidad = cantidad;
    }
}
