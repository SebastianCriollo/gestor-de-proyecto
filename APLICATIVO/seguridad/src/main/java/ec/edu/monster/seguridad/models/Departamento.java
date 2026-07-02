package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "PEDEP_DEPAR") // Nombre exacto de la tabla oficial
public class Departamento {

    @Id
    @Column(name = "PEDEP_CODIGO", length = 3) // Columna oficial del DDL
    private String codigo;

    @Column(name = "PEDEP_DESCRI", length = 50) // Columna oficial del DDL
    private String descripcion;

    // Constructores
    public Departamento() {}

    public Departamento(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}