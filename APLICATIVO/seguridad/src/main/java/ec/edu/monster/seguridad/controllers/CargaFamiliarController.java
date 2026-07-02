package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.CargaFamiliar;
import ec.edu.monster.seguridad.services.CargaFamiliarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados/{empleadoCodigo}/cargas")
@CrossOrigin(origins = "*")
public class CargaFamiliarController {

    @Autowired
    private CargaFamiliarService service;

    // ──────────────────────────────────────────────────────────────────────
    // GET /api/empleados/EMP001/cargas
    // Lista todas las cargas familiares de un empleado
    // ──────────────────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<CargaFamiliar>> listar(@PathVariable String empleadoCodigo) {
        return ResponseEntity.ok(service.obtenerPorEmpleado(empleadoCodigo));
    }

    // ──────────────────────────────────────────────────────────────────────
    // POST /api/empleados/EMP001/cargas
    // Agrega una nueva carga familiar. Body esperado:
    // {
    //   "nombre":           "Juan García",
    //   "parentesco":       "Hijo",
    //   "fechaNacimiento":  "2015-03-10",
    //   "discapacidad":     false
    // }
    // ──────────────────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> crear(
            @PathVariable String empleadoCodigo,
            @RequestBody CargaFamiliar carga) {
        try {
            carga.setEmpleadoCodigo(empleadoCodigo);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(service.guardar(carga));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al guardar carga familiar: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    // PUT /api/empleados/EMP001/cargas/Juan García
    // Actualiza parentesco, fecha de nacimiento y discapacidad.
    // El nombre (parte de la PK) no cambia.
    // ──────────────────────────────────────────────────────────────────────
    @PutMapping("/{nombre}")
    public ResponseEntity<?> actualizar(
            @PathVariable String empleadoCodigo,
            @PathVariable String nombre,
            @RequestBody CargaFamiliar info) {
        return service.actualizar(empleadoCodigo, nombre, info)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────────────────
    // DELETE /api/empleados/EMP001/cargas/Juan García
    // Elimina una carga familiar por su PK compuesta
    // ──────────────────────────────────────────────────────────────────────
    @DeleteMapping("/{nombre}")
    public ResponseEntity<?> eliminar(
            @PathVariable String empleadoCodigo,
            @PathVariable String nombre) {
        if (service.eliminar(empleadoCodigo, nombre)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}