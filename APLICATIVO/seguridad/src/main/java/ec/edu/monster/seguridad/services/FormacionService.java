package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.Formacion;
import ec.edu.monster.seguridad.models.FormacionId;
import ec.edu.monster.seguridad.repositories.FormacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class FormacionService {

    @Autowired
    private FormacionRepository repository;

    // ── Listar toda la formación de un empleado ────────────────
    public List<Formacion> obtenerPorEmpleado(String empleadoCodigo) {
        return repository.findByEmpleadoCodigo(empleadoCodigo);
    }

    // ── Buscar un registro específico por PK compuesta ─────────
    public Optional<Formacion> obtenerPorId(String empleadoCodigo, String titulo) {
        return repository.findById(new FormacionId(empleadoCodigo, titulo));
    }

    // ── Crear nuevo registro de formación ──────────────────────
    public Formacion guardar(Formacion formacion) {
        FormacionId id = new FormacionId(
                formacion.getEmpleadoCodigo(),
                formacion.getTitulo());
        if (repository.existsById(id)) {
            throw new IllegalArgumentException(
                "Ya existe un registro con el título: " + formacion.getTitulo());
        }
        return repository.save(formacion);
    }

    // ── Actualizar registro existente ──────────────────────────
    // La PK (empleadoCodigo + titulo) viene en la URL y no se modifica
    public Optional<Formacion> actualizar(String empleadoCodigo, String titulo, Formacion info) {
        return repository.findById(new FormacionId(empleadoCodigo, titulo))
                .map(existente -> {
                    existente.setInstitucion(info.getInstitucion());
                    existente.setNivel(info.getNivel());
                    existente.setAnio(info.getAnio());
                    return repository.save(existente);
                });
    }

    // ── Eliminar un registro por PK compuesta ─────────────────
    public boolean eliminar(String empleadoCodigo, String titulo) {
        FormacionId id = new FormacionId(empleadoCodigo, titulo);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}