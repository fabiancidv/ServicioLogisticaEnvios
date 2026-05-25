package com.PerfulandiaSPA.ServicioLogisticaEnvios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Envio;

@Repository
public interface EnvioRepository extends JpaRepository<Envio,Long>{
    
}
