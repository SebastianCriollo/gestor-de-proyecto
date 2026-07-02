package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.UsuarioPerfil;
import ec.edu.monster.seguridad.models.UsuarioPerfilId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsuarioPerfilRepository extends JpaRepository<UsuarioPerfil, UsuarioPerfilId> {

    // Todos los usuarios asignados a un perfil específico
    List<UsuarioPerfil> findByPerfilCodigo(String perfilCodigo);

    // Todos los perfiles asignados a un usuario específico
    List<UsuarioPerfil> findByUsuarioCodigo(String usuarioCodigo);

    // Elimina todas las asignaciones de un perfil
    void deleteByPerfilCodigo(String perfilCodigo);
}