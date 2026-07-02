package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Departamento;
import ec.edu.monster.seguridad.services.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departamentos")
public class DepartamentoController {

    @Autowired
    private DepartamentoService service;

    // GET: http://localhost:8080/api/departamentos (Lista todos)
    @GetMapping
    public List<Departamento> listarTodos() {
        return service.obtenerTodos();
    }

    // GET: http://localhost:8080/api/departamentos/D01 (Busca uno en específico)
    @GetMapping("/{codigo}")
    public ResponseEntity<Departamento> obtenerPorCodigo(@PathVariable String codigo) {
        return service.obtenerPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: http://localhost:8080/api/departamentos (Crea uno nuevo)
    @PostMapping
    public Departamento crear(@RequestBody Departamento departamento) {
        return service.guardar(departamento);
    }

    // PUT: http://localhost:8080/api/departamentos/D01 (Actualiza uno existente)
    @PutMapping("/{codigo}")
    public ResponseEntity<Departamento> actualizar(@PathVariable String codigo, @RequestBody Departamento departamentoInfo) {
        return service.obtenerPorCodigo(codigo).map(existente -> {
            // Solo permitimos actualizar la descripción, el código es intocable
            existente.setDescripcion(departamentoInfo.getDescripcion());
            return ResponseEntity.ok(service.guardar(existente));
        }).orElse(ResponseEntity.notFound().build());
    }

    // DELETE: http://localhost:8080/api/departamentos/D01 (Elimina)
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> eliminar(@PathVariable String codigo) {
        if (service.eliminar(codigo)) {
            return ResponseEntity.ok().build(); // 200 OK
        }
        return ResponseEntity.notFound().build(); // 404 No encontrado
    }
}