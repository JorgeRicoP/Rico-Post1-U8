package com.example.cleanpedidos.usecase;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import com.example.cleanpedidos.usecase.impl.CrearPedidoService;
import com.example.cleanpedidos.usecase.port.PedidoRepositoryPort;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CrearPedidoServiceTest {

    @Test
    void debeCrearPedido() {

        PedidoRepositoryPort repoFake = new PedidoRepositoryPort() {

            @Override
            public void guardar(Pedido pedido) {}

            @Override
            public Optional<Pedido> buscarPorId(PedidoId id) {
                return Optional.empty();
            }

            @Override
            public List<Pedido> buscarTodos() {
                return List.of();
            }
        };

        CrearPedidoService service = new CrearPedidoService(repoFake);

        LineaPedidoDto linea = new LineaPedidoDto(
                "Laptop",
                1,
                new BigDecimal("1500")
        );

        PedidoId id = service.ejecutar("Ash", List.of(linea));

        assertNotNull(id);
    }
}