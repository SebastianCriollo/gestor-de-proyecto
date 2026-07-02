package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.OpcionPerfil;
import ec.edu.monster.seguridad.models.OpcionPerfilId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OpcionPerfilRepository extends JpaRepository<OpcionPerfil, OpcionPerfilId> {

    // Todas las opciones asignadas a un perfil
    List<OpcionPerfil> findByPerfilCodigo(String perfilCodigo);

    // Elimina todas las opciones de un perfil
    void deleteByPerfilCodigo(String perfilCodigo);
}