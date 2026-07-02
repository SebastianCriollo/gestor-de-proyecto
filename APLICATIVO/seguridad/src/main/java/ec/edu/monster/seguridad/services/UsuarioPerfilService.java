package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.dtos.UsuarioPerfilDTO;
import ec.edu.monster.seguridad.models.Usuario;
import ec.edu.monster.seguridad.models.UsuarioPerfil;
import ec.edu.monster.seguridad.models.UsuarioPerfilId;
import ec.edu.monster.seguridad.repositories.UsuarioPerfilRepository;
import ec.edu.monster.seguridad.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioPerfilService {

    @Autowired
    private UsuarioPerfilRepository usuarioPerfilRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // ──────────────────────────────────────────────────────────
    // USUARIOS ASIGNADOS a un perfil
    // Devuelve lista de UsuarioPerfilDTO con datos del usuario
    // ──────────────────────────────────────────────────────────
    public List<UsuarioPerfilDTO> obtenerAsignados(String perfilCodigo) {
        return usuarioPerfilRepository.findByPerfilCodigo(perfilCodigo)
                .stream()
                .map(up -> {
                    String nombre = usuarioRepository.findById(up.getUsuarioCodigo())
                            .map(u -> u.getUsername())
                            .orElse(up.getUsuarioCodigo());
                    return new UsuarioPerfilDTO(up.getUsuarioCodigo(), nombre, perfilCodigo);
                })
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────
    // USUARIOS NO ASIGNADOS a un perfil
    // Todos los usuarios menos los que ya tienen el perfil
    // ──────────────────────────────────────────────────────────
    public List<UsuarioPerfilDTO> obtenerNoAsignados(String perfilCodigo) {
        // Códigos ya asignados al perfil
        List<String> asignados = usuarioPerfilRepository.findByPerfilCodigo(perfilCodigo)
                .stream()
                .map(UsuarioPerfil::getUsuarioCodigo)
                .collect(Collectors.toList());

        // Todos los usuarios que NO están en la lista de asignados
        return usuarioRepository.findAll()
                .stream()
                .filter(u -> !asignados.contains(u.getCodigo()))
                .map(u -> new UsuarioPerfilDTO(u.getCodigo(), u.getUsername(), null))
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────
    // ASIGNAR un usuario a un perfil
    // ──────────────────────────────────────────────────────────
    public UsuarioPerfil asignar(String usuarioCodigo, String perfilCodigo) {
        UsuarioPerfilId id = new UsuarioPerfilId(usuarioCodigo, perfilCodigo);
        if (usuarioPerfilRepository.existsById(id)) {
            throw new IllegalArgumentException(
                "El usuario " + usuarioCodigo + " ya tiene asignado el perfil " + perfilCodigo);
        }
        return usuarioPerfilRepository.save(new UsuarioPerfil(usuarioCodigo, perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // QUITAR un usuario de un perfil
    // ──────────────────────────────────────────────────────────
    public boolean quitar(String usuarioCodigo, String perfilCodigo) {
        UsuarioPerfilId id = new UsuarioPerfilId(usuarioCodigo, perfilCodigo);
        if (usuarioPerfilRepository.existsById(id)) {
            usuarioPerfilRepository.deleteById(id);
            return true;
        }
        return false;
    }
}