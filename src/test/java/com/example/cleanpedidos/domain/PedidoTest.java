package com.example.cleanpedidos.domain;

import com.example.cleanpedidos.domain.entity.Pedido;
import com.example.cleanpedidos.domain.valueobject.Dinero;
import com.example.cleanpedidos.domain.valueobject.PedidoId;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class PedidoTest {

    @Test
    void debeCrearPedidoCorrectamente() {

        Pedido pedido = new Pedido(PedidoId.nuevo(), "Ash");

        pedido.agregarLinea("Laptop", 1, new Dinero(new BigDecimal("1500")));

        pedido.confirmar();

        assertNotNull(pedido);
    }
}