package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.dtos.UsuarioPerfilDTO;
import ec.edu.monster.seguridad.models.UsuarioPerfil;
import ec.edu.monster.seguridad.services.UsuarioPerfilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/perfiles/{perfilCodigo}/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioPerfilController {

    @Autowired
    private UsuarioPerfilService service;

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles/P01/usuarios/asignados
    // Lista usuarios YA asignados al perfil
    // Usado para poblar la columna derecha del dual-list
    // ──────────────────────────────────────────────────────────
    @GetMapping("/asignados")
    public ResponseEntity<List<UsuarioPerfilDTO>> listarAsignados(
            @PathVariable String perfilCodigo) {
        return ResponseEntity.ok(service.obtenerAsignados(perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // GET /api/perfiles/P01/usuarios/no-asignados
    // Lista usuarios NO asignados al perfil
    // Usado para poblar la columna izquierda del dual-list
    // ──────────────────────────────────────────────────────────
    @GetMapping("/no-asignados")
    public ResponseEntity<List<UsuarioPerfilDTO>> listarNoAsignados(
            @PathVariable String perfilCodigo) {
        return ResponseEntity.ok(service.obtenerNoAsignados(perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // POST /api/perfiles/P01/usuarios/asignar
    // Asigna un usuario al perfil
    // Body: { "usuarioCodigo": "US001" }
    // ──────────────────────────────────────────────────────────
    @PostMapping("/asignar")
    public ResponseEntity<?> asignar(
            @PathVariable String perfilCodigo,
            @RequestBody UsuarioPerfilDTO body) {
        try {
            UsuarioPerfil resultado = service.asignar(body.getUsuarioCodigo(), perfilCodigo);
            return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al asignar usuario: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────
    // DELETE /api/perfiles/P01/usuarios/US001
    // Quita un usuario del perfil
    // ──────────────────────────────────────────────────────────
    @DeleteMapping("/{usuarioCodigo}")
    public ResponseEntity<?> quitar(
            @PathVariable String perfilCodigo,
            @PathVariable String usuarioCodigo) {
        if (service.quitar(usuarioCodigo, perfilCodigo)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}