package com.example.cleanpedidos.adapter.in.web.dto;

import java.math.BigDecimal;

public record LineaResponse(
        String productoNombre,
        int cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal      // ← ya calculado, listo para mostrar
) {}