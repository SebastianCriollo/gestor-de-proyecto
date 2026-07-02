package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.dtos.EmpleadoDTO;
import ec.edu.monster.seguridad.models.Empleado;
import ec.edu.monster.seguridad.services.EmpleadoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/empleados")
@CrossOrigin(origins = "*")
public class EmpleadoController {

    @Autowired
    private EmpleadoService service;

    // Ruta de la carpeta de uploads (configurada en application.properties)
    @Value("${app.uploads.dir:uploads/fotos}")
    private String uploadsDir;

    // GET /api/empleados
    @GetMapping
    public ResponseEntity<List<EmpleadoDTO>> listarTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    // GET /api/empleados/EMP001
    @GetMapping("/{codigo}")
    public ResponseEntity<EmpleadoDTO> obtenerPorCodigo(@PathVariable String codigo) {
        return service.obtenerPorCodigo(codigo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/empleados/catalogos/sexos
    @GetMapping("/catalogos/sexos")
    public ResponseEntity<?> listarSexos() {
        return ResponseEntity.ok(service.obtenerSexos());
    }

    // GET /api/empleados/catalogos/estados
    @GetMapping("/catalogos/estados")
    public ResponseEntity<?> listarEstados() {
        return ResponseEntity.ok(service.obtenerEstados());
    }

    // POST /api/empleados
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Empleado empleado) {
        try {
            EmpleadoDTO creado = service.crear(empleado);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear el empleado: " + e.getMessage());
        }
    }

    // PUT /api/empleados/EMP001
    @PutMapping("/{codigo}")
    public ResponseEntity<?> actualizar(
            @PathVariable String codigo,
            @RequestBody Empleado empleadoInfo) {
        return service.actualizar(codigo, empleadoInfo)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ──────────────────────────────────────────────────────────────────────
    // POST /api/empleados/EMP001/foto
    // Sube la foto del empleado al servidor y guarda el nombre en PEEMP_FOTO
    // Acepta: multipart/form-data con campo "foto"
    // Devuelve: { "nombreArchivo": "EMP001_uuid.jpg", "url": "/uploads/fotos/EMP001_uuid.jpg" }
    // ──────────────────────────────────────────────────────────────────────
    @PostMapping("/{codigo}/foto")
    public ResponseEntity<?> subirFoto(
            @PathVariable String codigo,
            @RequestParam("foto") MultipartFile foto) {
        try {
            // Validar que sea imagen
            String contentType = foto.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return ResponseEntity.badRequest()
                        .body("Solo se permiten archivos de imagen.");
            }

            // Crear carpeta si no existe
            Path dirPath = Paths.get(uploadsDir);
            Files.createDirectories(dirPath);

            // Generar nombre único: EMP001_uuid.ext
            String ext = foto.getOriginalFilename() != null
                    ? foto.getOriginalFilename().substring(foto.getOriginalFilename().lastIndexOf('.'))
                    : ".jpg";
            String nombreArchivo = codigo + "_" + UUID.randomUUID().toString().substring(0, 8) + ext;

            // Guardar archivo en disco
            Path destino = dirPath.resolve(nombreArchivo);
            Files.copy(foto.getInputStream(), destino, StandardCopyOption.REPLACE_EXISTING);

            // Actualizar PEEMP_FOTO en la BD
            service.actualizarFoto(codigo, nombreArchivo);

            return ResponseEntity.ok(Map.of(
                    "nombreArchivo", nombreArchivo,
                    "url", "/uploads/fotos/" + nombreArchivo
            ));

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar la foto: " + e.getMessage());
        }
    }

    // DELETE /api/empleados/EMP001
    @DeleteMapping("/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable String codigo) {
        try {
            if (service.eliminar(codigo)) return ResponseEntity.ok().build();
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("No se puede eliminar: el empleado tiene registros asociados.");
        }
    }
}