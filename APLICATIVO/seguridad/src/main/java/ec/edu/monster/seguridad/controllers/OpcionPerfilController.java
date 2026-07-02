package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Opcion;
import ec.edu.monster.seguridad.models.OpcionPerfil;
import ec.edu.monster.seguridad.services.OpcionPerfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/perfiles/{perfilCodigo}/opciones")
@CrossOrigin(origins = "*")
public class OpcionPerfilController {

    @Autowired
    private OpcionPerfilService service;

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles/P01/opciones/asignadas
    // Lista opciones YA asignadas al perfil (columna derecha)
    // ──────────────────────────────────────────────────────────
    @GetMapping("/asignadas")
    public ResponseEntity<List<Opcion>> listarAsignadas(
            @PathVariable String perfilCodigo) {
        return ResponseEntity.ok(service.obtenerAsignadas(perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles/P01/opciones/no-asignadas
    // Lista opciones NO asignadas al perfil (columna izquierda)
    // ──────────────────────────────────────────────────────────
    @GetMapping("/no-asignadas")
    public ResponseEntity<List<Opcion>> listarNoAsignadas(
            @PathVariable String perfilCodigo) {
        return ResponseEntity.ok(service.obtenerNoAsignadas(perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // POST /api/perfiles/P01/opciones/asignar
    // Asigna una opción al perfil
    // Body: { "opcionCodigo": "OP01" }
    // ──────────────────────────────────────────────────────────
    @PostMapping("/asignar")
    public ResponseEntity<?> asignar(
            @PathVariable String perfilCodigo,
            @RequestBody Map<String, String> body) {
        try {
            String opcionCodigo = body.get("opcionCodigo");
            if (opcionCodigo == null || opcionCodigo.isBlank()) {
                return ResponseEntity.badRequest().body("El código de opción es requerido.");
            }
            OpcionPerfil resultado = service.asignar(opcionCodigo, perfilCodigo);
            return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al asignar opción: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────
    // DELETE /api/perfiles/P01/opciones/OP01
    // Quita una opción del perfil
    // ──────────────────────────────────────────────────────────
    @DeleteMapping("/{opcionCodigo}")
    public ResponseEntity<?> quitar(
            @PathVariable String perfilCodigo,
            @PathVariable String opcionCodigo) {
        if (service.quitar(opcionCodigo, perfilCodigo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}