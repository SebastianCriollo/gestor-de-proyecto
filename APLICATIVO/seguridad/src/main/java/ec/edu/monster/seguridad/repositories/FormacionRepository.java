package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Formacion;
import ec.edu.monster.seguridad.models.FormacionId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormacionRepository extends JpaRepository<Formacion, FormacionId> {

    // Busca todos los registros de formación de un empleado específico
    List<Formacion> findByEmpleadoCodigo(String empleadoCodigo);

    // Elimina todos los registros de formación de un empleado
    void deleteByEmpleadoCodigo(String empleadoCodigo);
}