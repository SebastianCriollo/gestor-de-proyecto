package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Cargo;
import ec.edu.monster.seguridad.models.CargoId; // Importamos la clase de la llave
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CargoRepository extends JpaRepository<Cargo, CargoId> {
    // Hereda de forma automática todos los métodos como save(), findAll(), deleteById(), etc.
}