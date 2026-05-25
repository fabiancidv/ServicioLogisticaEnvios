package com.PerfulandiaSPA.ServicioLogisticaEnvios.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "productos_reabastecimiento")
public class ProductoReabastecimiento {
    private Long productoId;
    private int cantidad;
}
