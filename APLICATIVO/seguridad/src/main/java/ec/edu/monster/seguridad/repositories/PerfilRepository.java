package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Perfil;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PerfilRepository extends JpaRepository<Perfil, String> {
    // Hereda findAll(), findById(), save(), deleteById()
}