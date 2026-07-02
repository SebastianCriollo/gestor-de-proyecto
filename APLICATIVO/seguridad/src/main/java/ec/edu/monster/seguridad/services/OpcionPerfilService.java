package ec.edu.monster.seguridad.services;

import ec.edu.monster.seguridad.models.Opcion;
import ec.edu.monster.seguridad.models.OpcionPerfil;
import ec.edu.monster.seguridad.models.OpcionPerfilId;
import ec.edu.monster.seguridad.repositories.OpcionPerfilRepository;
import ec.edu.monster.seguridad.repositories.OpcionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OpcionPerfilService {

    @Autowired
    private OpcionPerfilRepository opcionPerfilRepository;

    @Autowired
    private OpcionRepository opcionRepository;

    // ──────────────────────────────────────────────────────────
    // OPCIONES ASIGNADAS a un perfil (columna derecha)
    // ──────────────────────────────────────────────────────────
    public List<Opcion> obtenerAsignadas(String perfilCodigo) {
        List<String> codigos = opcionPerfilRepository
                .findByPerfilCodigo(perfilCodigo)
                .stream()
                .map(OpcionPerfil::getOpcionCodigo)
                .collect(Collectors.toList());

        return opcionRepository.findAll()
                .stream()
                .filter(o -> codigos.contains(o.getCodigo()))
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────
    // OPCIONES NO ASIGNADAS a un perfil (columna izquierda)
    // ──────────────────────────────────────────────────────────
    public List<Opcion> obtenerNoAsignadas(String perfilCodigo) {
        List<String> asignadas = opcionPerfilRepository
                .findByPerfilCodigo(perfilCodigo)
                .stream()
                .map(OpcionPerfil::getOpcionCodigo)
                .collect(Collectors.toList());

        return opcionRepository.findAll()
                .stream()
                .filter(o -> !asignadas.contains(o.getCodigo()))
                .collect(Collectors.toList());
    }

    // ──────────────────────────────────────────────────────────
    // ASIGNAR una opción a un perfil
    // ──────────────────────────────────────────────────────────
    public OpcionPerfil asignar(String opcionCodigo, String perfilCodigo) {
        OpcionPerfilId id = new OpcionPerfilId(opcionCodigo, perfilCodigo);
        if (opcionPerfilRepository.existsById(id)) {
            throw new IllegalArgumentException(
                "La opción " + opcionCodigo + " ya está asignada al perfil " + perfilCodigo);
        }
        return opcionPerfilRepository.save(new OpcionPerfil(opcionCodigo, perfilCodigo));
    }

    // ──────────────────────────────────────────────────────────
    // QUITAR una opción de un perfil
    // ──────────────────────────────────────────────────────────
    public boolean quitar(String opcionCodigo, String perfilCodigo) {
        OpcionPerfilId id = new OpcionPerfilId(opcionCodigo, perfilCodigo);
        if (opcionPerfilRepository.existsById(id)) {
            opcionPerfilRepository.deleteById(id);
            return true;
        }
        return false;
    }
}