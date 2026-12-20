package ec.edu.espe.apipedidos.service;

import ec.edu.espe.apipedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Service
public class PedidoService {

    // Pedidos almacenados en memoria
    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Carlos", 150.0, "APROBADO"),
            new Pedido(2L, "Ana", 100.0, "APROBADO"),
            new Pedido(3L, "Carlos", 200.0, "APROBADO"),
            new Pedido(4L, "Luis", 80.0, "PENDIENTE"),
            new Pedido(5L, "Ana", 180.0, "PENDIENTE"),
            new Pedido(6L, "Maria", 90.0, "PENDIENTE")
    );

    // Predicate: condición de filtrado
    private final Predicate<Pedido> filtroAprobados =
            p -> p.getEstado().equals("APROBADO")
                    && p.getTotal() >= 100;

    // Function: transformación del nombre
    private final Function<Pedido, String> nombreMayusculas =
            p -> p.getCliente().toUpperCase();

    // Consumer: mostrar resumen en consola
    private final Consumer<Pedido> mostrarResumen =
            p -> System.out.println(
                    p.getId() + " - " +
                            p.getCliente() + " - $" +
                            p.getTotal() + " - " +
                            p.getEstado()
            );

    // Supplier: proporcionar mensaje de estado
    private final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos disponible";

    // Programación funcional con Streams
    public List<String> obtenerClientesAprobados() {
        return pedidos.stream()
                .filter(filtroAprobados)
                .map(nombreMayusculas)
                .distinct()
                .sorted()
                .toList();
    }

    public void mostrarPedidos() {
        pedidos.forEach(mostrarResumen);
    }

    public String obtenerEstado() {
        return mensajeEstado.get();
    }

    // Programación reactiva: todos los pedidos
    public Flux<Pedido> listarPedidos() {
        return Flux.fromIterable(pedidos);
    }

    // Programación reactiva: pedidos aprobados
    public Flux<Pedido> listarAprobados() {
        return Flux.fromIterable(pedidos)
                .filter(filtroAprobados);
    }

    // Consultar un pedido por identificador
    public Mono<Pedido> buscarPorId(Long id) {
        return Flux.fromIterable(pedidos)
                .filter(p -> p.getId().equals(id))
                .next();
    }

    // Emisión progresiva de eventos SSE
    public Flux<Pedido> generarEventos() {
        return Flux.fromIterable(pedidos)
                .take(5)
                .delayElements(Duration.ofSeconds(1));
    }

    @jakarta.annotation.PostConstruct
    public void inicializarServicio() {
        System.out.println(obtenerEstado());
        mostrarPedidos();
    }
}