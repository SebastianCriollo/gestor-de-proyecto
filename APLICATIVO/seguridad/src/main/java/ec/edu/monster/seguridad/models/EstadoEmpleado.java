package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "peese_estemp")
public class EstadoEmpleado {

    @Id
    @Column(name = "PEESE_CODIGO", length = 2)
    private String codigo;

    @Column(name = "DESCRIPCIONESTEMPLE", length = 20)
    private String descripcion;

    public EstadoEmpleado() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}