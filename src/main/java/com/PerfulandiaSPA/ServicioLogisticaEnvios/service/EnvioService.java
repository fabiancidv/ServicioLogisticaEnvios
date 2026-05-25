package com.PerfulandiaSPA.ServicioLogisticaEnvios.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.PerfulandiaSPA.ServicioLogisticaEnvios.dto.PedidoDTO;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Envio;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.EstadoEnvio;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.model.Ruta;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.repository.EnvioRepository;
import com.PerfulandiaSPA.ServicioLogisticaEnvios.repository.RutaRepository;


@Transactional
@Service
public class EnvioService {
    @Autowired
    EnvioRepository envioRepository;

    @Autowired
    RutaRepository rutaRepository;

    @Autowired
    RestTemplate restTemplate;

    public Envio crearEnvio(Long pedidoId){
        String urlPedido = "http://localhost:8082/api/v1/pedidos/" + pedidoId;
        PedidoDTO pedido = restTemplate.getForObject(urlPedido, PedidoDTO.class);

        if (pedido == null){
            return null;
        }

        LocalDateTime fecha = LocalDateTime.now();
        Envio envio = new Envio();
        envio.setPedidoId(pedido.getId());
        envio.setClienteId(pedido.getClienteId());
        envio.setFechaEnvio(fecha);
        envio.setGuiaSeguimiento(null);
        envio.setDireccionDestino(pedido.getDireccion());
        envio.setTipoEnvio(pedido.getTipoEnvio());
        envio.setEstado(EstadoEnvio.PREPARANDO);
        return envioRepository.save(envio);
    }

    public Ruta crearRuta(Long envioId, String vehiculo, double distancia){
        Envio envio = envioRepository.findById(envioId).orElse(null);
        if (envio == null){
            return null;
        }
        Ruta ruta = new Ruta();
        ruta.setClienteId(envio.getClienteId());
        ruta.setDireccionDestino(envio.getDireccionDestino());
        ruta.setVehiculoAsignado(vehiculo);
        ruta.setEnvioOrdenado(envio);
        ruta.setDistanciaTotal(distancia);
        return rutaRepository.save(ruta);
    }

    public List<Double> optimizarRuta(String nombreVehiculo){
        Ruta vehiculo = rutaRepository.findByVehiculoAsignado(nombreVehiculo).orElse(null);
        if (vehiculo != null) {
            return null;
        }
        List<Ruta> listaRutas = rutaRepository.findAll();
        List<Double> listaDistancias = new ArrayList<>();
        for (Ruta ruta : listaRutas) {
            listaDistancias.add(ruta.getDistanciaTotal());
        }
        Collections.sort(listaDistancias);
        return listaDistancias;
    }

    public Envio seguimientoEnvio(Long envioId, String guiaSeguimiento){
        Envio envio = envioRepository.findById(envioId).orElse(null);
        if (envio != null){
            envio.setGuiaSeguimiento(guiaSeguimiento);
            return envio;
        }
        return null;
    }

    public Envio actualizarEstado(Long envioId, EstadoEnvio nuevoEstado){
        Envio envio = envioRepository.findById(envioId).orElse(null);
        if (envio != null){
            envio.setEstado(nuevoEstado);
        }
        return null;
    }

}
