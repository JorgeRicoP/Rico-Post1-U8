package com.example.cleanpedidos.adapter.out.persistence;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class PedidoRepositoryAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository jpa;

    public PedidoRepositoryAdapter(PedidoJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public void guardar(Pedido pedido) {
        jpa.save(toEntity(pedido));
    }

    @Override
    public Optional<Pedido> buscarPorId(PedidoId id) {
        return jpa.findById(id.toString()).map(this::toDomain);
    }

    @Override
    public List<Pedido> buscarTodos() {
        return jpa.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private Pedido toDomain(PedidoJpaEntity e) {
        Pedido pedido = new Pedido(
                new PedidoId(UUID.fromString(e.getId())),
                e.getClienteNombre()
        );
        e.getLineas().forEach(l ->
                pedido.agregarLinea(
                        l.getProductoNombre(),
                        l.getCantidad(),
                        new Dinero(l.getPrecioUnitario())
                )
        );
        if ("CONFIRMADO".equals(e.getEstado())) pedido.confirmar();
        return pedido;
    }

    private PedidoJpaEntity toEntity(Pedido p) {
        List<LineaPedidoJpa> lineas = p.getLineas().stream()
                .map(l -> new LineaPedidoJpa(
                        l.productoNombre(),
                        l.cantidad(),
                        l.precioUnitario().cantidad()
                ))
                .collect(Collectors.toList());
        return new PedidoJpaEntity(
                p.getId().toString(),
                p.getClienteNombre(),
                p.getEstado().name(),
                lineas
        );
    }
}