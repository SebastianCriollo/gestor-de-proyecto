package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.CargaFamiliar;
import ec.edu.monster.seguridad.models.CargaFamiliarId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CargaFamiliarRepository extends JpaRepository<CargaFamiliar, CargaFamiliarId> {

    // Busca todas las cargas familiares de un empleado específico
    List<CargaFamiliar> findByEmpleadoCodigo(String empleadoCodigo);

    // Elimina todas las cargas familiares de un empleado
    void deleteByEmpleadoCodigo(String empleadoCodigo);
}