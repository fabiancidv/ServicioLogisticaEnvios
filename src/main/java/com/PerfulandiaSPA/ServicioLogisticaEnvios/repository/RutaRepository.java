package com.PerfulandiaSPA.ServicioLogisticaEnvios.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Ruta;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Long>{
    Optional<Ruta> findByVehiculoAsignado(String vehiculoAsignado);
}
