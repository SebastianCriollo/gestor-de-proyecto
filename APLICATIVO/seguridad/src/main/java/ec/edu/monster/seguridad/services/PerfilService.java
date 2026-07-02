package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.Perfil;
import ec.edu.monster.seguridad.repositories.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository repository;

    // ── Listar todos los perfiles ──────────────────────────────
    public List<Perfil> obtenerTodos() {
        return repository.findAll();
    }

    // ── Buscar perfil por código ───────────────────────────────
    public Optional<Perfil> obtenerPorCodigo(String codigo) {
        return repository.findById(codigo);
    }

    // ── Crear nuevo perfil ─────────────────────────────────────
    public Perfil guardar(Perfil perfil) {
        if (repository.existsById(perfil.getCodigo())) {
            throw new IllegalArgumentException(
                "Ya existe un perfil con el código: " + perfil.getCodigo());
        }
        return repository.save(perfil);
    }

    // ── Actualizar descripción del perfil ──────────────────────
    public Optional<Perfil> actualizar(String codigo, Perfil info) {
        return repository.findById(codigo).map(existente -> {
            existente.setDescripcion(info.getDescripcion());
            return repository.save(existente);
        });
    }

    // ── Eliminar perfil ────────────────────────────────────────
    public boolean eliminar(String codigo) {
        if (repository.existsById(codigo)) {
            repository.deleteById(codigo);
            return true;
        }
        return false;
    }
}