package com.pedidos.api_pedidos_reactiva;

import com.pedidos.api_pedidos_reactiva.service.PedidoService;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private final PedidoService service = new PedidoService();

    @Test
    void a_filtradoAprobadosMayorIgual100() {
        StepVerifier.create(service.obtenerAprobadosReactivo())
                .expectNextCount(3) // 3 aprobados >=100
                .verifyComplete();
    }

    @Test
    void b_exclusionPedidoPendiente() {
        StepVerifier.create(service.obtenerAprobadosReactivo())
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .expectNextMatches(p -> !p.getEstado().equals("PENDIENTE"))
                .verifyComplete();
    }

    @Test
    void c_ordenamientoYEliminacionDuplicados() {
        List<String> nombres = service.obtenerNombresAprobadosMayores100();
        assertEquals(List.of("ANA", "LUIS"), nombres);
    }

    @Test
    void d_consultaIdInexistente() {
        // Arrange: id 99 no existe
        // Act + Assert
        StepVerifier.create(service.obtenerPorIdReactivo(99L))
                .verifyComplete(); // Mono vacío
    }
}