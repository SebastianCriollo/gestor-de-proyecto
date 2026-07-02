package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Opcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OpcionRepository extends JpaRepository<Opcion, String> {
    // Hereda findAll(), findById(), save(), deleteById()
}