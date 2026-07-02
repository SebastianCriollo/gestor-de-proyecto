package ec.edu.monster.seguridad.repositories; // Ajusta el paquete si es necesario

import ec.edu.monster.seguridad.models.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, String> {
    
    // Con solo heredar de JpaRepository, Java ya sabe cómo guardar, 
    // buscar, listar y eliminar departamentos usando la llave primaria (String).
    
}
