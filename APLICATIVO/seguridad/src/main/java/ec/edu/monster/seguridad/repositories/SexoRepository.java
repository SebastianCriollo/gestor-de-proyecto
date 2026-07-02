package ec.edu.monster.seguridad.repositories;

import ec.edu.monster.seguridad.models.Sexo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SexoRepository extends JpaRepository<Sexo, String> {}