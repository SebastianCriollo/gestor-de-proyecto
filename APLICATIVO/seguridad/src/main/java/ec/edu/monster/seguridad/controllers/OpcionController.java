package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Opcion;
import ec.edu.monster.seguridad.services.OpcionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/opciones")
@CrossOrigin(origins = "*")
public class OpcionController {

    @Autowired
    private OpcionService service;

    // GET /api/opciones
    @GetMapping
    public ResponseEntity<List<Opcion>> listarTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    // GET /api/opciones/OP01
    @GetMapping("/{codigo}")
    public ResponseEntity<Opcion> obtenerPorCodigo(@PathVariable String codigo) {
        return service.obtenerPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/opciones
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Opcion opcion) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(opcion));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear opción: " + e.getMessage());
        }
    }

    // PUT /api/opciones/OP01
    @PutMapping("/{codigo}")
    public ResponseEntity<?> actualizar(
            @PathVariable String codigo,
            @RequestBody Opcion info) {
        return service.actualizar(codigo, info)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/opciones/OP01
    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable String codigo) {
        try {
            if (service.eliminar(codigo)) return ResponseEntity.ok().build();
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("No se puede eliminar: la opción tiene registros asociados.");
        }
    }
}