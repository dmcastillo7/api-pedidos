package ec.edu.espe.apipedidos.service;

import ec.edu.espe.apipedidos.model.Pedido;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private final PedidoService service = new PedidoService();

    @Test
    void filtrarPedidosAprobados() {

        // Arrange
        List<Long> idsEsperados = List.of(1L, 2L, 3L);

        // Act
        Flux<Pedido> resultado = service.listarAprobados();

        // Assert
        StepVerifier.create(resultado.collectList())
                .assertNext(pedidos -> {

                    assertEquals(3, pedidos.size());

                    assertEquals(
                            idsEsperados,
                            pedidos.stream()
                                    .map(Pedido::getId)
                                    .toList()
                    );

                    assertTrue(pedidos.stream()
                            .allMatch(p ->
                                    p.getEstado().equals("APROBADO")
                                            && p.getTotal() >= 100));

                })
                .verifyComplete();
    }

    @Test
    void excluirPedidoPendiente() {

        // Arrange
        Long idPendiente = 5L;

        // Act
        Flux<Pedido> resultado = service.listarAprobados();

        // Assert
        StepVerifier.create(resultado.collectList())
                .assertNext(pedidos ->
                        assertTrue(pedidos.stream()
                                .noneMatch(p ->
                                        p.getId().equals(idPendiente)
                                                || p.getEstado().equals("PENDIENTE")))
                )
                .verifyComplete();
    }

    @Test
    void ordenarClientesYEliminarDuplicados() {

        // Arrange
        List<String> esperado = List.of("ANA", "CARLOS");

        // Act
        List<String> resultado =
                service.obtenerClientesAprobados();

        // Assert
        assertEquals(esperado, resultado);
    }

    @Test
    void consultarPedidoInexistente() {

        // Arrange
        Long idInexistente = 999L;

        // Act
        Mono<Pedido> resultado =
                service.buscarPorId(idInexistente);

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }
}