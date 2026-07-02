package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {

    // Busca usuario por username (XEUSU_NOMUSU) — usado en login
    Optional<Usuario> findByUsername(String username);

    // Busca usuario por código de empleado — para evitar duplicados
    Optional<Usuario> findByEmpleadoCodigo(String empleadoCodigo);
}