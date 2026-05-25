package com.PerfulandiaSPA.ServicioLogisticaEnvios.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.OrdenCompra;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.ProductoReabastecimiento;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Proveedor;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.repository.ProveedorRepository;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.request.ReabastecimientoRequest;

@Transactional
@Service
public class ProveedorService {
    @Autowired
    ProveedorRepository proveedorRepository;

    @Autowired
    RestTemplate restTemplate;

    public Proveedor crearProveedor(Proveedor datos){
        return proveedorRepository.save(datos);
    }

    public List<Proveedor> listarProveedores(){
        return proveedorRepository.findAll();
    }

    public Proveedor actualizarProveedor(Proveedor datos, Long proveedorId){
        Proveedor proveedor = proveedorRepository.findById(proveedorId).orElse(null);
        proveedor.setNombre(datos.getNombre());
        proveedor.setContacto(datos.getContacto());
        proveedor.setCategoria(datos.getCategoria());
        proveedor.setDireccion(datos.getDireccion());
        return proveedorRepository.save(proveedor);
    }

    public void borrarProveedor(Long proveedorId){
        proveedorRepository.deleteById(proveedorId);
    }

    public String realizarPedidoAbastecimiento(Long stockId, int cantidad){
        ReabastecimientoRequest reabastecimiento = new ReabastecimientoRequest(stockId, cantidad);
        String urlReabastecimiento = "http://localhost:8081/api/v1/stocks";
        restTemplate.postForObject(urlReabastecimiento, reabastecimiento, null);
        return "Mensaje de reabastecimiento enviado con exito";
    }

    public OrdenCompra generarOrdenCompra(){
        return
    }

    public List<ProductoReabastecimiento> recepcionMercaderia(){
        return
    }
}
