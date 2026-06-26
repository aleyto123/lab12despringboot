package com.tecsup.controller;

import com.tecsup.model.Pedido;
import com.tecsup.services.PedidoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Long id) {
        Pedido pedido = service.obtener(id);
        return pedido == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pedido);
    }

    @PostMapping
    public Pedido guardar(@Valid @RequestBody Pedido pedido) {
        return service.guardar(pedido);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(@PathVariable Long id, @Valid @RequestBody Pedido pedido) {
        Pedido actualizado = service.actualizar(id, pedido);
        return actualizado == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(actualizado);
    }

    @PatchMapping("/{id}/anular")
    public ResponseEntity<Pedido> anular(@PathVariable Long id) {
        Pedido pedido = service.cambiarEstado(id, "ANULADO");
        return pedido == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pedido);
    }

    @PatchMapping("/{id}/atender")
    public ResponseEntity<Pedido> atender(@PathVariable Long id) {
        Pedido pedido = service.cambiarEstado(id, "ATENDIDO");
        return pedido == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pedido);
    }

    @PatchMapping("/{id}/pendiente")
    public ResponseEntity<Pedido> pendiente(@PathVariable Long id) {
        Pedido pedido = service.cambiarEstado(id, "PENDIENTE");
        return pedido == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(pedido);
    }
}
