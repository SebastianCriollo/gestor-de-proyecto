package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.Opcion;
import ec.edu.monster.seguridad.repositories.OpcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OpcionService {

    @Autowired
    private OpcionRepository repository;

    // ── Listar todas las opciones ──────────────────────────────
    public List<Opcion> obtenerTodos() {
        return repository.findAll();
    }

    // ── Buscar opción por código ───────────────────────────────
    public Optional<Opcion> obtenerPorCodigo(String codigo) {
        return repository.findById(codigo);
    }

    // ── Crear nueva opción ─────────────────────────────────────
    public Opcion guardar(Opcion opcion) {
        if (repository.existsById(opcion.getCodigo())) {
            throw new IllegalArgumentException(
                "Ya existe una opción con el código: " + opcion.getCodigo());
        }
        return repository.save(opcion);
    }

    // ── Actualizar opción ──────────────────────────────────────
    public Optional<Opcion> actualizar(String codigo, Opcion info) {
        return repository.findById(codigo).map(existente -> {
            existente.setDescripcion(info.getDescripcion());
            existente.setUrl(info.getUrl());
            existente.setSistemaCodigo(info.getSistemaCodigo());
            return repository.save(existente);
        });
    }

    // ── Eliminar opción ────────────────────────────────────────
    public boolean eliminar(String codigo) {
        if (repository.existsById(codigo)) {
            repository.deleteById(codigo);
            return true;
        }
        return false;
    }
}