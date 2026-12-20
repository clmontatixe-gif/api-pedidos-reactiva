package com.pedidos.api_pedidos_reactiva;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PedidoControllerIntegrationTest {

    @LocalServerPort
    private int port;

    private WebTestClient webTestClient;

    @BeforeEach
    void setUp() {
        webTestClient = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + port)
                .build();
    }

    @Test
    void getAprobados_devuelve200() {
        webTestClient.get().uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Object.class)
                .hasSize(3);
    }

    @Test
    void getIdInexistente_devuelve404() {
        webTestClient.get().uri("/api/pedidos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}