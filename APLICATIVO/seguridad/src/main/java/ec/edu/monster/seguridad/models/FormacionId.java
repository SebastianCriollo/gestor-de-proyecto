package ec.edu.monster.seguridad.models;

import java.io.Serializable;
import java.util.Objects;

public class FormacionId implements Serializable {

    private String empleadoCodigo;
    private String titulo;

    public FormacionId() {}

    public FormacionId(String empleadoCodigo, String titulo) {
        this.empleadoCodigo = empleadoCodigo;
        this.titulo         = titulo;
    }

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FormacionId that = (FormacionId) o;
        return Objects.equals(empleadoCodigo, that.empleadoCodigo) &&
               Objects.equals(titulo, that.titulo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(empleadoCodigo, titulo);
    }
}