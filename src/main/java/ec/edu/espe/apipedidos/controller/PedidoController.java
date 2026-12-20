package ec.edu.espe.apipedidos.controller;

import ec.edu.espe.apipedidos.model.Pedido;
import ec.edu.espe.apipedidos.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    // Inyección de dependencias por constructor
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    // Listar todos los pedidos
    @GetMapping
    public Flux<Pedido> listarPedidos() {
        return service.listarPedidos();
    }

    // Listar pedidos aprobados con total >= 100
    @GetMapping("/aprobados")
    public Flux<Pedido> listarAprobados() {
        return service.listarAprobados();
    }

    // Buscar un pedido por ID
    @GetMapping("/{id}")
    public Mono<Pedido> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .switchIfEmpty(Mono.error(
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Pedido no encontrado"
                        )
                ));
    }

    // Emitir eventos SSE
    @GetMapping(
            value = "/eventos",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<Pedido> eventos() {
        return service.generarEventos();
    }
}