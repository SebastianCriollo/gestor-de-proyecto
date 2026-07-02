package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Formacion;
import ec.edu.monster.seguridad.services.FormacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados/{empleadoCodigo}/formacion")
@CrossOrigin(origins = "*")
public class FormacionController {

    @Autowired
    private FormacionService service;

    // ──────────────────────────────────────────────────────────────────────
    // GET /api/empleados/EMP001/formacion
    // Lista toda la formación académica de un empleado
    // ──────────────────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Formacion>> listar(@PathVariable String empleadoCodigo) {
        return ResponseEntity.ok(service.obtenerPorEmpleado(empleadoCodigo));
    }

    // ──────────────────────────────────────────────────────────────────────
    // POST /api/empleados/EMP001/formacion
    // Agrega un nuevo registro de formación. Body esperado:
    // {
    //   "titulo":      "Ing. en Sistemas",
    //   "institucion": "Universidad Central",
    //   "nivel":       "Superior",
    //   "anio":        2022
    // }
    // ──────────────────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> crear(
            @PathVariable String empleadoCodigo,
            @RequestBody Formacion formacion) {
        try {
            formacion.setEmpleadoCodigo(empleadoCodigo);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(service.guardar(formacion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al guardar formación: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────────────────
    // PUT /api/empleados/EMP001/formacion/Ing. en Sistemas
    // Actualiza institución, nivel y año. El título (parte de la PK) no cambia.
    // ──────────────────────────────────────────────────────────────────────
    @PutMapping("/{titulo}")
    public ResponseEntity<?> actualizar(
            @PathVariable String empleadoCodigo,
            @PathVariable String titulo,
            @RequestBody Formacion info) {
        return service.actualizar(empleadoCodigo, titulo, info)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────────────────
    // DELETE /api/empleados/EMP001/formacion/Ing. en Sistemas
    // Elimina un registro de formación por su PK compuesta
    // ──────────────────────────────────────────────────────────────────────
    @DeleteMapping("/{titulo}")
    public ResponseEntity<?> eliminar(
            @PathVariable String empleadoCodigo,
            @PathVariable String titulo) {
        if (service.eliminar(empleadoCodigo, titulo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}