package com.PerfulandiaSPA.ServicioLogisticaEnvios.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Proveedor;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor,Long>{
    
}
