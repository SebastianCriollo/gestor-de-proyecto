package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.CargaFamiliar;
import ec.edu.monster.seguridad.models.CargaFamiliarId;
import ec.edu.monster.seguridad.repositories.CargaFamiliarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CargaFamiliarService {

    @Autowired
    private CargaFamiliarRepository repository;

    // ── Listar todas las cargas familiares de un empleado ──────
    public List<CargaFamiliar> obtenerPorEmpleado(String empleadoCodigo) {
        return repository.findByEmpleadoCodigo(empleadoCodigo);
    }

    // ── Buscar un registro específico por PK compuesta ─────────
    public Optional<CargaFamiliar> obtenerPorId(String empleadoCodigo, String nombre) {
        return repository.findById(new CargaFamiliarId(empleadoCodigo, nombre));
    }

    // ── Crear nuevo registro de carga familiar ─────────────────
    public CargaFamiliar guardar(CargaFamiliar carga) {
        CargaFamiliarId id = new CargaFamiliarId(
                carga.getEmpleadoCodigo(),
                carga.getNombre());
        if (repository.existsById(id)) {
            throw new IllegalArgumentException(
                "Ya existe una carga familiar con el nombre: " + carga.getNombre());
        }
        return repository.save(carga);
    }

    // ── Actualizar registro existente ──────────────────────────
    // La PK (empleadoCodigo + nombre) viene en la URL y no se modifica
    public Optional<CargaFamiliar> actualizar(String empleadoCodigo, String nombre, CargaFamiliar info) {
        return repository.findById(new CargaFamiliarId(empleadoCodigo, nombre))
                .map(existente -> {
                    existente.setParentesco(info.getParentesco());
                    existente.setFechaNacimiento(info.getFechaNacimiento());
                    existente.setDiscapacidad(info.getDiscapacidad());
                    return repository.save(existente);
                });
    }

    // ── Eliminar un registro por PK compuesta ──────────────────
    public boolean eliminar(String empleadoCodigo, String nombre) {
        CargaFamiliarId id = new CargaFamiliarId(empleadoCodigo, nombre);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}