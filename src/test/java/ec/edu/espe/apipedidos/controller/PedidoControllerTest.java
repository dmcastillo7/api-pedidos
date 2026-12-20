package ec.edu.espe.apipedidos.controller;

import ec.edu.espe.apipedidos.model.Pedido;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class PedidoControllerTest {

    @LocalServerPort
    private int puerto;

    private WebTestClient webTestClient;

    @BeforeEach
    void configurar() {
        webTestClient = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + puerto)
                .build();
    }

    @Test
    void consultarPedidosAprobadosRetorna200() {

        // Arrange
        String url = "/api/pedidos/aprobados";

        // Act
        var respuesta = webTestClient.get()
                .uri(url)
                .exchange();

        // Assert
        respuesta.expectStatus().isOk()
                .expectBodyList(Pedido.class)
                .hasSize(3)
                .value(pedidos -> {
                    assertTrue(pedidos.stream()
                            .allMatch(p ->
                                    p.getEstado().equals("APROBADO")
                                            && p.getTotal() >= 100));
                });
    }

    @Test
    void consultarPedidoInexistenteRetorna404() {

        // Arrange
        String url = "/api/pedidos/999";

        // Act
        var respuesta = webTestClient.get()
                .uri(url)
                .exchange();

        // Assert
        respuesta.expectStatus().isNotFound();
    }
}