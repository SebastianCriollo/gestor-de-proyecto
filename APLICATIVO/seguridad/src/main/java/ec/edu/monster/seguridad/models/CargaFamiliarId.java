package ec.edu.monster.seguridad.models;

import java.io.Serializable;
import java.util.Objects;

public class CargaFamiliarId implements Serializable {

    private String empleadoCodigo;
    private String nombre;

    public CargaFamiliarId() {}

    public CargaFamiliarId(String empleadoCodigo, String nombre) {
        this.empleadoCodigo = empleadoCodigo;
        this.nombre         = nombre;
    }

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargaFamiliarId that = (CargaFamiliarId) o;
        return Objects.equals(empleadoCodigo, that.empleadoCodigo) &&
               Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empleadoCodigo, nombre);
    }
}