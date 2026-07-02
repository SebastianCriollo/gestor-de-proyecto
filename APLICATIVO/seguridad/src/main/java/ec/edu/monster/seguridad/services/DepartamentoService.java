package ec.edu.monster.seguridad.services; 

import ec.edu.monster.seguridad.models.Departamento;
import ec.edu.monster.seguridad.repositories.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartamentoService {

    @Autowired
    private DepartamentoRepository repository;

    // 1. Leer todos los departamentos (Read)
    public List<Departamento> obtenerTodos() {
        return repository.findAll();
    }

    // 2. Leer un departamento específico por su código (Read)
    public Optional<Departamento> obtenerPorCodigo(String codigo) {
        return repository.findById(codigo);
    }

    // 3. Crear o Actualizar un departamento (Create / Update)
    public Departamento guardar(Departamento departamento) {
        // Al usar .save(), Spring Boot es inteligente: 
        // Si el código ya existe, lo actualiza. Si no existe, lo crea.
        return repository.save(departamento);
    }

    // 4. Eliminar un departamento (Delete)
    public boolean eliminar(String codigo) {
        if (repository.existsById(codigo)) {
            repository.deleteById(codigo);
            return true;
        }
        return false; // Retorna falso si intentan borrar un código que no existe
    }
}