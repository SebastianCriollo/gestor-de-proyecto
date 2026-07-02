package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.dtos.CargoDTO;
import ec.edu.monster.seguridad.models.Cargo;
import ec.edu.monster.seguridad.models.CargoId;
import ec.edu.monster.seguridad.models.Departamento;
import ec.edu.monster.seguridad.models.Empleado;
import ec.edu.monster.seguridad.repositories.CargoRepository;
import ec.edu.monster.seguridad.repositories.DepartamentoRepository;
import ec.edu.monster.seguridad.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CargoService {

    @Autowired
    private CargoRepository cargoRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private DepartamentoRepository departamentoRepository;

    // ──────────────────────────────────────────────────────────────────────
    // MÉTODO PRIVADO: Convierte una entidad Cargo en un CargoDTO
    // Resuelve los nombres de Empleado y Departamento desde sus repositorios.
    // Si el código no existe en la tabla referenciada, muestra el código
    // entre paréntesis para no romper la UI (ej: "(EMP999 sin registro)")
    // ──────────────────────────────────────────────────────────────────────
    private CargoDTO toDTO(Cargo cargo) {

        // Resolver nombre del empleado: "Apellidos, Nombres"
        String empleadoNombre = empleadoRepository
                .findById(cargo.getEmpleadoCodigo())
                .map(e -> e.getApellidos() + ", " + e.getNombres())
                .orElse("(" + cargo.getEmpleadoCodigo() + " sin registro)");

        // Resolver nombre del departamento
        String departamentoNombre = departamentoRepository
                .findById(cargo.getDepartamentoCodigo())
                .map(Departamento::getDescripcion)
                .orElse("(" + cargo.getDepartamentoCodigo() + " sin registro)");

        return new CargoDTO(
                cargo.getEmpleadoCodigo(),
                cargo.getDepartamentoCodigo(),
                empleadoNombre,
                departamentoNombre,
                cargo.getDescripcion(),
                cargo.getFechaInicio(),
                cargo.getFechaFin()
        );
    }

    // ──────────────────────────────────────────────────────────────────────
    // LISTAR TODOS — Devuelve todos los cargos como DTOs con nombres resueltos
    // ──────────────────────────────────────────────────────────────────────
    public List<CargoDTO> obtenerTodos() {
        return cargoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────────────────
    // OBTENER UNO — Busca un cargo por su llave compuesta y lo devuelve como DTO
    // Usado por el frontend para precargar el formulario de edición
    // ──────────────────────────────────────────────────────────────────────
    public Optional<CargoDTO> obtenerPorId(String empleadoCodigo, String departamentoCodigo) {
        CargoId id = new CargoId(empleadoCodigo, departamentoCodigo);
        return cargoRepository.findById(id).map(this::toDTO);
    }

    // ──────────────────────────────────────────────────────────────────────
    // GUARDAR — Crea o actualiza un cargo
    // Recibe la entidad Cargo directamente desde el controlador
    // Devuelve un DTO con los nombres resueltos para confirmar al frontend
    // ──────────────────────────────────────────────────────────────────────
    public CargoDTO guardar(Cargo cargo) {
        Cargo guardado = cargoRepository.save(cargo);
        return toDTO(guardado);
    }

    // ──────────────────────────────────────────────────────────────────────
    // ELIMINAR — Usa la llave compuesta CargoId
    // Devuelve true si existía y fue eliminado, false si no se encontró
    // ──────────────────────────────────────────────────────────────────────
    public boolean eliminar(String empleadoCodigo, String departamentoCodigo) {
        CargoId id = new CargoId(empleadoCodigo, departamentoCodigo);
        if (cargoRepository.existsById(id)) {
            cargoRepository.deleteById(id);
            return true;
        }
        return false;
    }
}