package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.EstadoEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoEmpleadoRepository extends JpaRepository<EstadoEmpleado, String> {}