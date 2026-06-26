package com.tecsup.services;

import com.tecsup.client.ClienteClient;
import com.tecsup.client.ProductoClient;
import com.tecsup.model.Pedido;
import com.tecsup.repository.PedidoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository repo;
    private final ClienteClient clienteClient;
    private final ProductoClient productoClient;

    public PedidoService(PedidoRepository repo, ClienteClient clienteClient, ProductoClient productoClient) {
        this.repo = repo;
        this.clienteClient = clienteClient;
        this.productoClient = productoClient;
    }

    public List<Pedido> listar() {
        List<Pedido> pedidos = repo.findAll();
        pedidos.forEach(this::completarDatos);
        return pedidos;
    }

    public Pedido guardar(Pedido pedido) {
        if (pedido.getEstado() == null || pedido.getEstado().isBlank()) {
            pedido.setEstado("PENDIENTE");
        }
        Pedido guardado = repo.save(pedido);
        completarDatos(guardado);
        return guardado;
    }

    public Pedido obtener(Long id) {
        Pedido pedido = repo.findById(id).orElse(null);
        if (pedido != null) {
            completarDatos(pedido);
        }
        return pedido;
    }

    public Pedido actualizar(Long id, Pedido pedido) {
        Pedido actual = repo.findById(id).orElse(null);
        if (actual == null) {
            return null;
        }
        actual.setClienteId(pedido.getClienteId());
        actual.setProductoId(pedido.getProductoId());
        actual.setCantidad(pedido.getCantidad());
        actual.setEstado(pedido.getEstado());
        Pedido actualizado = repo.save(actual);
        completarDatos(actualizado);
        return actualizado;
    }

    public Pedido cambiarEstado(Long id, String estado) {
        Pedido pedido = repo.findById(id).orElse(null);
        if (pedido == null) {
            return null;
        }
        pedido.setEstado(estado);
        Pedido actualizado = repo.save(pedido);
        completarDatos(actualizado);
        return actualizado;
    }

    private void completarDatos(Pedido pedido) {
        pedido.setCliente(clienteClient.obtenerCliente(pedido.getClienteId()));
        pedido.setProducto(productoClient.obtenerProducto(pedido.getProductoId()));
    }
}
