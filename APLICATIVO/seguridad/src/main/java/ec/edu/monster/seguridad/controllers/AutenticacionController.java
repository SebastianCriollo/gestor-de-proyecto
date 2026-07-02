package ec.edu.monster.seguridad.controllers;

import ec.edu.monster.seguridad.models.Usuario;
import ec.edu.monster.seguridad.repositories.UsuarioRepository;
import ec.edu.monster.seguridad.services.AutenticacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AutenticacionController {

    @Autowired
    private AutenticacionService autenticacionService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // ──────────────────────────────────────────────────────────
    // POST /api/auth/register
    // Registra un nuevo usuario (llamado desde empleados.html)
    // Body: { codigoEmpleado, password, piefirma }
    // ──────────────────────────────────────────────────────────
    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody Map<String, String> body) {
        try {
            String codigoEmpleado = body.get("codigoEmpleado");
            String password       = body.get("password");
            String piefirma       = body.getOrDefault("piefirma", "Firma Autorizada");

            if (codigoEmpleado == null || password == null) {
                return ResponseEntity.badRequest()
                        .body("Los campos codigoEmpleado y password son requeridos.");
            }

            Usuario nuevo = autenticacionService.registrarUsuario(
                    codigoEmpleado, codigoEmpleado, password, piefirma);

            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "mensaje",       "Usuario creado correctamente.",
                    "codigo",        nuevo.getCodigo(),
                    "username",      nuevo.getUsername(),
                    "primerIngreso", nuevo.isPrimerIngreso()
            ));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al registrar usuario: " + e.getMessage());
        }
    }

    // ──────────────────────────────────────────────────────────
    // POST /api/auth/login
    // Valida credenciales y retorna datos del usuario
    // Body: { username, password }
    // Respuesta: { codigo, username, primerIngreso }
    // ──────────────────────────────────────────────────────────
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        // Acepta tanto "username" como "codigoEmpleado" para compatibilidad
        String username = body.get("username") != null
                ? body.get("username")
                : body.get("codigoEmpleado");
        String password = body.get("password");

        if (username == null || password == null) {
            return ResponseEntity.badRequest()
                    .body("Los campos username/codigoEmpleado y password son requeridos.");
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario o contraseña incorrectos.");
        }

        Usuario usuario = usuarioOpt.get();

        // Verificar estado activo
        if (!"A".equals(usuario.getEstadoCodigo())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Tu cuenta está inactiva. Contacta al administrador.");
        }

        // Verificar contraseña
        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Usuario o contraseña incorrectos.");
        }

        // Login exitoso — retornar datos incluyendo si debe cambiar contraseña
        return ResponseEntity.ok(Map.of(
                "codigo",        usuario.getCodigo(),
                "username",      usuario.getUsername(),
                "empleadoCodigo",usuario.getEmpleadoCodigo(),
                "primerIngreso", usuario.isPrimerIngreso()
        ));
    }

    // ──────────────────────────────────────────────────────────
    // POST /api/auth/cambiar-password
    // Cambia la contraseña del usuario y marca primerIngreso = false
    // Body: { username, passwordActual, passwordNueva }
    // ──────────────────────────────────────────────────────────
    @PostMapping("/cambiar-password")
    public ResponseEntity<?> cambiarPassword(@RequestBody Map<String, String> body) {
        String username        = body.get("username");
        String passwordActual  = body.get("passwordActual");
        String passwordNueva   = body.get("passwordNueva");

        if (username == null || passwordActual == null || passwordNueva == null) {
            return ResponseEntity.badRequest()
                    .body("Todos los campos son requeridos.");
        }

        if (passwordNueva.length() < 6) {
            return ResponseEntity.badRequest()
                    .body("La nueva contraseña debe tener al menos 6 caracteres.");
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);

        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Usuario no encontrado.");
        }

        Usuario usuario = usuarioOpt.get();

        // Verificar contraseña actual
        if (!passwordEncoder.matches(passwordActual, usuario.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("La contraseña actual es incorrecta.");
        }

        // Validar que la nueva contraseña sea diferente a la actual
        if (passwordEncoder.matches(passwordNueva, usuario.getPassword())) {
            return ResponseEntity.badRequest()
                    .body("La nueva contraseña debe ser diferente a la actual.");
        }

        // Actualizar contraseña y marcar primerIngreso = false
        usuario.setPassword(passwordEncoder.encode(passwordNueva));
        usuario.setPrimerIngreso(false);
        usuario.setFechaModi(LocalDateTime.now());
        usuarioRepository.save(usuario);

        return ResponseEntity.ok(Map.of(
                "mensaje", "Contraseña actualizada correctamente.",
                "username", usuario.getUsername()
        ));
    }

    // ──────────────────────────────────────────────────────────
    // GET /api/auth/mis-opciones?usuarioCodigo=US001
    // Devuelve las opciones asignadas al perfil del usuario
    // ──────────────────────────────────────────────────────────
    @Autowired
    private ec.edu.monster.seguridad.repositories.UsuarioPerfilRepository usuarioPerfilRepository;

    @Autowired
    private ec.edu.monster.seguridad.repositories.OpcionPerfilRepository opcionPerfilRepository;

    @Autowired
    private ec.edu.monster.seguridad.repositories.OpcionRepository opcionRepository;

    @GetMapping("/mis-opciones")
    public ResponseEntity<?> misOpciones(@RequestParam String usuarioCodigo) {
        try {
            // 1. Obtener los perfiles del usuario
            List<String> perfilesCodigos = usuarioPerfilRepository
                    .findByUsuarioCodigo(usuarioCodigo)
                    .stream()
                    .map(ec.edu.monster.seguridad.models.UsuarioPerfil::getPerfilCodigo)
                    .collect(Collectors.toList());

            if (perfilesCodigos.isEmpty()) {
                return ResponseEntity.ok(Collections.emptyList());
            }

            // 2. Obtener los códigos de opciones de todos sus perfiles
            Set<String> opcionesCodigos = perfilesCodigos.stream()
                    .flatMap(perfilCod -> opcionPerfilRepository
                            .findByPerfilCodigo(perfilCod)
                            .stream()
                            .map(ec.edu.monster.seguridad.models.OpcionPerfil::getOpcionCodigo))
                    .collect(Collectors.toSet());

            // 3. Cargar los objetos Opcion completos
            List<ec.edu.monster.seguridad.models.Opcion> opciones = opcionRepository.findAll()
                    .stream()
                    .filter(o -> opcionesCodigos.contains(o.getCodigo()))
                    .collect(Collectors.toList());

            return ResponseEntity.ok(opciones);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al cargar opciones: " + e.getMessage());
        }
    }
}