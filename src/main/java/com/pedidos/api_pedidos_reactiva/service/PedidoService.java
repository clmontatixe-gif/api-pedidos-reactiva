package com.pedidos.api_pedidos_reactiva.service;

import com.pedidos.api_pedidos_reactiva.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.Duration;
import java.util.List;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final List<Pedido> pedidos = new ArrayList<>(List.of(
            new Pedido(1L, "Ana", 150.0, "APROBADO"),
            new Pedido(2L, "Luis", 100.0, "APROBADO"),
            new Pedido(3L, "Ana", 200.0, "APROBADO"),
            new Pedido(4L, "Carlos", 80.0, "PENDIENTE"),
            new Pedido(5L, "Maria", 50.0, "PENDIENTE"),
            new Pedido(6L, "Luis", 90.0, "PENDIENTE")
    ));

    public final Predicate<Pedido> esAprobadoMayorIgual100 =
            p -> "APROBADO".equals(p.getEstado()) && p.getTotal() >= 100;

    public final Function<Pedido, String> clienteEnMayusculas =
            p -> p.getCliente().toUpperCase();

    public final Consumer<Pedido> mostrarResumen =
            p -> System.out.println("Pedido " + p.getId() + " - " + p.getCliente() + " - " + p.getTotal() + " - " + p.getEstado());

    public final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos en memoria activo - Total pedidos: " + pedidos.size();

    public List<Pedido> obtenerTodos() {
        return pedidos;
    }

    public List<String> obtenerNombresAprobadosMayores100() {
        return pedidos.stream()
                .filter(esAprobadoMayorIgual100)
                .map(clienteEnMayusculas)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    public Flux<Pedido> obtenerTodosReactivo() {
        return Flux.fromIterable(pedidos);
    }

    public Flux<Pedido> obtenerAprobadosReactivo() {
        return Flux.fromIterable(pedidos)
                .filter(esAprobadoMayorIgual100);
    }

    public Mono<Pedido> obtenerPorIdReactivo(Long id) {
        return Flux.fromIterable(pedidos)
                .filter(p -> p.getId().equals(id))
                .next(); // Mono vacío si no existe -> luego el Controller lo convierte en 404
    }

    public Flux<String> obtenerEventos() {
        return Flux.just(
                "Evento 1: Pedido recibido",
                "Evento 2: Pedido validado",
                "Evento 3: Pedido aprobado",
                "Evento 4: Pedido en preparación",
                "Evento 5: Pedido enviado",
                "Evento 6: Pedido entregado"
        ).delayElements(Duration.ofSeconds(1)); // no bloqueante, no es Thread.sleep()
    }
}