package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, String> {
    // JpaRepository<Empleado, String> porque PEEMP_CODIGO es char(6) → String
    // Hereda automáticamente: findAll(), findById(), save(), deleteById(), etc.
}