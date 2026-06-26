package com.tecsup.services;

import com.tecsup.model.Cliente;
import com.tecsup.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    private final ClienteRepository repo;

    public ClienteService(ClienteRepository repo) {
        this.repo = repo;
    }

    public List<Cliente> listar() {
        return repo.findAll();
    }

    public Cliente guardar(Cliente cliente) {
        return repo.save(cliente);
    }

    public Cliente obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente actual = obtener(id);
        if (actual == null) {
            return null;
        }
        actual.setNombre(cliente.getNombre());
        actual.setApellidos(cliente.getApellidos());
        actual.setDireccion(cliente.getDireccion());
        actual.setEstado(cliente.getEstado());
        actual.setNroDni(cliente.getNroDni());
        return repo.save(actual);
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
