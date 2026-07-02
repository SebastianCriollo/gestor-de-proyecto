package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Perfil;
import ec.edu.monster.seguridad.services.PerfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles")
@CrossOrigin(origins = "*")
public class PerfilController {

    @Autowired
    private PerfilService service;

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles
    // Lista todos los perfiles para poblar el <select>
    // ──────────────────────────────────────────────────────────
    @GetMapping
    public ResponseEntity<List<Perfil>> listarTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles/P01
    // Busca un perfil por código
    // ──────────────────────────────────────────────────────────
    @GetMapping("/{codigo}")
    public ResponseEntity<Perfil> obtenerPorCodigo(@PathVariable String codigo) {
        return service.obtenerPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────
    // POST /api/perfiles
    // Crea un nuevo perfil
    // Body: { "codigo": "P04", "descripcion": "Auditor" }
    // ──────────────────────────────────────────────────────────
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Perfil perfil) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(perfil));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear perfil: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────
    // PUT /api/perfiles/P01
    // Actualiza la descripción de un perfil
    // ──────────────────────────────────────────────────────────
    @PutMapping("/{codigo}")
    public ResponseEntity<?> actualizar(
            @PathVariable String codigo,
            @RequestBody Perfil info) {
        return service.actualizar(codigo, info)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────
    // DELETE /api/perfiles/P01
    // Elimina un perfil (CASCADE elimina sus asignaciones)
    // ──────────────────────────────────────────────────────────
    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable String codigo) {
        try {
            if (service.eliminar(codigo)) return ResponseEntity.ok().build();
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("No se puede eliminar: el perfil tiene registros asociados.");
        }
    }
}