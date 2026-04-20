package com.example.cleanpedidos.adapter.out.persistence;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "pedidos")
public class PedidoJpaEntity {

    @Id
    private String id;
    private String clienteNombre;
    private String estado;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "lineas_pedido", joinColumns = @JoinColumn(name = "pedido_id"))
    private List<LineaPedidoJpa> lineas = new ArrayList<>();

    protected PedidoJpaEntity() {}

    public PedidoJpaEntity(String id, String clienteNombre, String estado, List<LineaPedidoJpa> lineas) {
        this.id = id;
        this.clienteNombre = clienteNombre;
        this.estado = estado;
        this.lineas = lineas;
    }

    public String getId() { return id; }
    public String getClienteNombre() { return clienteNombre; }
    public String getEstado() { return estado; }
    public List<LineaPedidoJpa> getLineas() { return lineas; }
}

@Embeddable
class LineaPedidoJpa {

    private String productoNombre;
    private int cantidad;
    private BigDecimal precioUnitario;

    protected LineaPedidoJpa() {}

    public LineaPedidoJpa(String productoNombre, int cantidad, BigDecimal precioUnitario) {
        this.productoNombre = productoNombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getProductoNombre() { return productoNombre; }
    public int getCantidad() { return cantidad; }
    public BigDecimal getPrecioUnitario() { return precioUnitario; }
}