package com.pedidos.api_pedidos_reactiva.controller;

import com.pedidos.api_pedidos_reactiva.model.Pedido;
import com.pedidos.api_pedidos_reactiva.service.PedidoService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Pedido> obtenerTodos() {
        return service.obtenerTodosReactivo();
    }

    @GetMapping("/aprobados")
    public Flux<Pedido> obtenerAprobados() {
        return service.obtenerAprobadosReactivo();
    }

    @GetMapping("/aprobados/nombres")
    public List<String> obtenerNombresAprobados() {
        return service.obtenerNombresAprobadosMayores100();
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Pedido>> obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorIdReactivo(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @GetMapping(value = "/eventos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> obtenerEventos() {
        return service.obtenerEventos();
    }
}