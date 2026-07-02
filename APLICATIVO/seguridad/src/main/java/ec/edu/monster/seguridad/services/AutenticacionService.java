package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.Usuario;
import ec.edu.monster.seguridad.repositories.EmpleadoRepository;
import ec.edu.monster.seguridad.repositories.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AutenticacionService {

    private final EmpleadoRepository empleadoRepository;
    private final UsuarioRepository  usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AutenticacionService(EmpleadoRepository empleadoRepository,
                                UsuarioRepository usuarioRepository) {
        this.empleadoRepository = empleadoRepository;
        this.usuarioRepository  = usuarioRepository;
        this.passwordEncoder    = new BCryptPasswordEncoder();
    }

    // ──────────────────────────────────────────────────────────────────────
    // Genera el próximo código de usuario disponible
    // Formato: US001, US002, ... US999
    // ──────────────────────────────────────────────────────────────────────
    private String generarCodigoUsuario() {
        List<Usuario> todos = usuarioRepository.findAll();

        int maxNum = todos.stream()
                .map(Usuario::getCodigo)
                .filter(c -> c != null && c.matches("US\\d+"))
                .mapToInt(c -> Integer.parseInt(c.substring(2)))
                .max()
                .orElse(0);

        return String.format("US%03d", maxNum + 1);
    }

    // ──────────────────────────────────────────────────────────────────────
    // Registra un nuevo usuario hasheando la contraseña con BCrypt
    // ──────────────────────────────────────────────────────────────────────
    public Usuario registrarUsuario(String codigoEmpleado,
                                    String username,
                                    String passwordPlana,
                                    String piefirma) {

        // Validar que el empleado exista
        if (!empleadoRepository.existsById(codigoEmpleado)) {
            throw new RuntimeException(
                "Error: El empleado con código " + codigoEmpleado + " no existe.");
        }

        // Validar que el empleado no tenga ya un usuario
        if (usuarioRepository.findByEmpleadoCodigo(codigoEmpleado).isPresent()) {
            throw new RuntimeException(
                "El empleado " + codigoEmpleado + " ya tiene un usuario asignado.");
        }

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setCodigo(generarCodigoUsuario());       // US001, US002...
        nuevoUsuario.setEmpleadoCodigo(codigoEmpleado);
        nuevoUsuario.setUsername(username);
        nuevoUsuario.setPassword(passwordEncoder.encode(passwordPlana));
        nuevoUsuario.setPiefirma(piefirma != null ? piefirma : "Firma Autorizada");
        nuevoUsuario.setEstadoCodigo("A");                    // ← FIX: XEEST_CODIGO NOT NULL
        nuevoUsuario.setFechaCrea(LocalDateTime.now());
        nuevoUsuario.setFechaModi(LocalDateTime.now());

        return usuarioRepository.save(nuevoUsuario);
    }

    // ──────────────────────────────────────────────────────────────────────
    // Valida credenciales comparando texto plano con hash BCrypt almacenado
    // ──────────────────────────────────────────────────────────────────────
    public boolean iniciarSesion(String username, String passwordPlana) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByUsername(username);
        if (usuarioOpt.isEmpty()) return false;
        return passwordEncoder.matches(passwordPlana, usuarioOpt.get().getPassword());
    }
}