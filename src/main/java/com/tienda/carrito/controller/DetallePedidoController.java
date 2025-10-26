package com.tienda.carrito.controller;

import com.tienda.carrito.entity.DetallePedido;
import com.tienda.carrito.service.DetallePedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
public class DetallePedidoController {

    @Autowired
    private DetallePedidoService detallePedidoService;

    @GetMapping
    public List<DetallePedido> obtenerTodos() {
        return detallePedidoService.listarTodos();
    }

    @PostMapping
    public DetallePedido crearDetalle(@RequestBody DetallePedido detalle) {
        return detallePedidoService.guardar(detalle);
    }
}
