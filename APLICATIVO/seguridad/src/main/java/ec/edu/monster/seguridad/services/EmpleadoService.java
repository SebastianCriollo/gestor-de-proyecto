package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.dtos.EmpleadoDTO;
import ec.edu.monster.seguridad.models.Empleado;
import ec.edu.monster.seguridad.repositories.EmpleadoRepository;
import ec.edu.monster.seguridad.repositories.EstadoEmpleadoRepository;
import ec.edu.monster.seguridad.repositories.SexoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmpleadoService {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private SexoRepository sexoRepository;

    @Autowired
    private EstadoEmpleadoRepository estadoEmpleadoRepository;

    // ──────────────────────────────────────────────────────────────────────
    // MÉTODO PRIVADO: Convierte Empleado → EmpleadoDTO
    // Resuelve los nombres de Sexo y EstadoEmpleado desde sus repositorios.
    // Si el código FK no existe, muestra el código entre paréntesis.
    // ──────────────────────────────────────────────────────────────────────
    private EmpleadoDTO toDTO(Empleado emp) {

        String sexoNombre = sexoRepository
                .findById(emp.getSexoCodigo())
                .map(s -> s.getDescripcion())
                .orElse("(" + emp.getSexoCodigo() + ")");

        String estadoNombre = estadoEmpleadoRepository
                .findById(emp.getEstadoCodigo())
                .map(e -> e.getDescripcion())
                .orElse("(" + emp.getEstadoCodigo() + ")");

        EmpleadoDTO dto = new EmpleadoDTO(
                emp.getCodigo(),
                emp.getApellidos(),
                emp.getNombres(),
                emp.getCedula(),
                emp.getEmail(),
                emp.getTelefono(),
                emp.getSexoCodigo(),
                emp.getEstadoCodigo(),
                sexoNombre,
                estadoNombre
        );
        dto.setFoto(emp.getFoto()); // PEEMP_FOTO → nombre del archivo
        return dto;
    }

    // ──────────────────────────────────────────────────────────────────────
    // MÉTODO PRIVADO: Aplica defaults a los campos NOT NULL que no están
    // en el formulario básico, para no violar restricciones del DDL.
    // ──────────────────────────────────────────────────────────────────────
    private void aplicarDefaults(Empleado emp) {
        if (emp.getFechaNacimiento() == null)
            emp.setFechaNacimiento(LocalDate.now());

        if (emp.getFechaSalida() == null)
            emp.setFechaSalida(LocalDate.of(9999, 12, 31));

        if (emp.getDireccion() == null || emp.getDireccion().isBlank())
            emp.setDireccion("Sin especificar");

        if (emp.getTelefono() == null || emp.getTelefono().isBlank())
            emp.setTelefono("Sin especificar");

        if (emp.getPasaporte() == null || emp.getPasaporte().isBlank())
            emp.setPasaporte("N/A");

        // PEUBI_CODIGO NOT NULL → usamos la única ubicación que existe en BD
        if (emp.getUbicacionCodigo() == null || emp.getUbicacionCodigo().isBlank())
            emp.setUbicacionCodigo("U0001");

        // DISCAPA es BLOB NOT NULL → bytes vacíos como valor neutro
        // (se maneja en la entidad con @Column, Spring guarda byte[]{})
    }

    // ──────────────────────────────────────────────────────────────────────
    // LISTAR TODOS
    // ──────────────────────────────────────────────────────────────────────
    public List<EmpleadoDTO> obtenerTodos() {
        return empleadoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────────────────
    // OBTENER UNO por código
    // ──────────────────────────────────────────────────────────────────────
    public Optional<EmpleadoDTO> obtenerPorCodigo(String codigo) {
        return empleadoRepository.findById(codigo).map(this::toDTO);
    }

    // ──────────────────────────────────────────────────────────────────────
    // CREAR — Verifica que el código no exista antes de insertar
    // ──────────────────────────────────────────────────────────────────────
    public EmpleadoDTO crear(Empleado emp) {
        if (empleadoRepository.existsById(emp.getCodigo())) {
            throw new IllegalArgumentException(
                "Ya existe un empleado con el código: " + emp.getCodigo());
        }
        aplicarDefaults(emp);
        return toDTO(empleadoRepository.save(emp));
    }

    // ──────────────────────────────────────────────────────────────────────
    // ACTUALIZAR — Solo modifica los campos editables del formulario básico
    // El código (PK) viene en la URL y no se toca
    // ──────────────────────────────────────────────────────────────────────
    public Optional<EmpleadoDTO> actualizar(String codigo, Empleado info) {
        return empleadoRepository.findById(codigo).map(existente -> {
            // Campos editables del formulario básico
            existente.setApellidos(info.getApellidos());
            existente.setNombres(info.getNombres());
            existente.setCedula(info.getCedula());
            existente.setEmail(info.getEmail());
            existente.setTelefono(info.getTelefono());
            existente.setSexoCodigo(info.getSexoCodigo());
            existente.setEstadoCodigo(info.getEstadoCodigo());
            // Los campos NOT NULL que no están en el form se conservan intactos
            return toDTO(empleadoRepository.save(existente));
        });
    }


    // ──────────────────────────────────────────────────────────────────────
    // ACTUALIZAR FOTO — Guarda el nombre del archivo en PEEMP_FOTO
    // ──────────────────────────────────────────────────────────────────────
    public void actualizarFoto(String codigo, String nombreArchivo) {
        empleadoRepository.findById(codigo).ifPresent(emp -> {
            emp.setFoto(nombreArchivo);
            empleadoRepository.save(emp);
        });
    }

    // ──────────────────────────────────────────────────────────────────────
    // ELIMINAR
    // Devuelve false si el empleado no existe
    // ──────────────────────────────────────────────────────────────────────
    public boolean eliminar(String codigo) {
        if (empleadoRepository.existsById(codigo)) {
            empleadoRepository.deleteById(codigo);
            return true;
        }
        return false;
    }

    // ──────────────────────────────────────────────────────────────────────
    // CATÁLOGOS — Para poblar los <select> del formulario HTML
    // ──────────────────────────────────────────────────────────────────────
    public List<?> obtenerSexos() {
        return sexoRepository.findAll();
    }

    public List<?> obtenerEstados() {
        return estadoEmpleadoRepository.findAll();
    }
}