package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.dtos.CargoDTO;
import ec.edu.monster.seguridad.models.Cargo;
import ec.edu.monster.seguridad.services.CargoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargos")
@CrossOrigin(origins = "*")   // ← corrige el bug CORS que tenía la versión anterior
public class CargoController {

    @Autowired
    private CargoService service;

    // ──────────────────────────────────────────────────────────────────────
    // GET /api/cargos
    // Lista todos los cargos como DTOs (con nombres de empleado y departamento)
    // ──────────────────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<CargoDTO>> listarTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    // ──────────────────────────────────────────────────────────────────────
    // GET /api/cargos/{empleadoCodigo}/{departamentoCodigo}
    // Busca un cargo específico por su llave compuesta.
    // Usado por el frontend para precargar el formulario de edición.
    // Ejemplo: GET /api/cargos/EMP001/D01
    // ──────────────────────────────────────────────────────────────────────
    @GetMapping("/{empleadoCodigo}/{departamentoCodigo}")
    public ResponseEntity<CargoDTO> obtenerPorId(
            @PathVariable String empleadoCodigo,
            @PathVariable String departamentoCodigo) {

        return service.obtenerPorId(empleadoCodigo, departamentoCodigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────────────────
    // POST /api/cargos
    // Crea un nuevo cargo. El body debe tener:
    // { "empleadoCodigo", "departamentoCodigo", "descripcion",
    //   "fechaInicio", "fechaFin" }
    // Devuelve 201 CREATED + el DTO con nombres resueltos
    // ──────────────────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Cargo cargo) {
        try {
            CargoDTO creado = service.guardar(cargo);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear el cargo: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    // PUT /api/cargos/{empleadoCodigo}/{departamentoCodigo}
    // Actualiza descripcion, fechaInicio y fechaFin de un cargo existente.
    // La llave compuesta viene en la URL y NO se modifica.
    // Ejemplo: PUT /api/cargos/EMP001/D01
    // ──────────────────────────────────────────────────────────────────────
    @PutMapping("/{empleadoCodigo}/{departamentoCodigo}")
    public ResponseEntity<?> actualizar(
            @PathVariable String empleadoCodigo,
            @PathVariable String departamentoCodigo,
            @RequestBody Cargo cargoInfo) {

        return service.obtenerPorId(empleadoCodigo, departamentoCodigo)
                .map(existente -> {
                    // Reconstruimos la entidad con la llave original intacta
                    Cargo actualizado = new Cargo();
                    actualizado.setEmpleadoCodigo(empleadoCodigo);
                    actualizado.setDepartamentoCodigo(departamentoCodigo);
                    // Solo estos tres campos son editables
                    actualizado.setDescripcion(cargoInfo.getDescripcion());
                    actualizado.setFechaInicio(cargoInfo.getFechaInicio());
                    actualizado.setFechaFin(cargoInfo.getFechaFin());

                    CargoDTO resultado = service.guardar(actualizado);
                    return ResponseEntity.ok(resultado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────────────────
    // DELETE /api/cargos/{empleadoCodigo}/{departamentoCodigo}
    // Elimina un cargo por su llave compuesta en la URL (más REST que ?params)
    // Ejemplo: DELETE /api/cargos/EMP001/D01
    // ──────────────────────────────────────────────────────────────────────
    @DeleteMapping("/{empleadoCodigo}/{departamentoCodigo}")
    public ResponseEntity<Void> eliminar(
            @PathVariable String empleadoCodigo,
            @PathVariable String departamentoCodigo) {

        if (service.eliminar(empleadoCodigo, departamentoCodigo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}