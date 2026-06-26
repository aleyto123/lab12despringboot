package com.tecsup.services;

import com.tecsup.client.CategoriaClient;
import com.tecsup.dto.CategoriaDTO;
import com.tecsup.model.Producto;
import com.tecsup.repository.ProductoRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    private final CategoriaClient categoriaClient;

    public ProductoService(ProductoRepository repo, CategoriaClient categoriaClient) {
        this.repo = repo;
        this.categoriaClient = categoriaClient;
    }

    public List<Producto> listar() {
        List<Producto> productos = repo.findAll();
        productos.forEach(this::completarCategoria);
        return productos;
    }

    public Producto guardar(Producto producto) {
        Producto guardado = repo.save(producto);
        completarCategoria(guardado);
        return guardado;
    }

    public Producto obtener(Long id) {
        Producto producto = repo.findById(id).orElse(null);
        if (producto != null) {
            completarCategoria(producto);
        }
        return producto;
    }

    public Producto actualizar(Long id, Producto producto) {
        Producto actual = repo.findById(id).orElse(null);
        if (actual == null) {
            return null;
        }
        actual.setNombre(producto.getNombre());
        actual.setPrecio(producto.getPrecio());
        actual.setStock(producto.getStock());
        actual.setCategoriaId(producto.getCategoriaId());
        Producto actualizado = repo.save(actual);
        completarCategoria(actualizado);
        return actualizado;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    private void completarCategoria(Producto producto) {
        try {
            CategoriaDTO categoria = categoriaClient.obtenerCategoria(producto.getCategoriaId());
            producto.setCategoria(categoria);
        } catch (FeignException.NotFound ex) {
            producto.setCategoria(null);
        }
    }
}
