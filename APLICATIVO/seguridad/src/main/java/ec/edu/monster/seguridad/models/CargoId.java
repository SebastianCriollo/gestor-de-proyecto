package ec.edu.monster.seguridad.models;

import java.io.Serializable;
import java.util.Objects;

public class CargoId implements Serializable {
    
    private String empleadoCodigo;
    private String departamentoCodigo;

    public CargoId() {}

    public CargoId(String empleadoCodigo, String departamentoCodigo) {
        this.empleadoCodigo = empleadoCodigo;
        this.departamentoCodigo = departamentoCodigo;
    }

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getDepartamentoCodigo() { return departamentoCodigo; }
    public void setDepartamentoCodigo(String departamentoCodigo) { this.departamentoCodigo = departamentoCodigo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargoId cargoId = (CargoId) o;
        return Objects.equals(empleadoCodigo, cargoId.empleadoCodigo) &&
               Objects.equals(departamentoCodigo, cargoId.departamentoCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empleadoCodigo, departamentoCodigo);
    }
}