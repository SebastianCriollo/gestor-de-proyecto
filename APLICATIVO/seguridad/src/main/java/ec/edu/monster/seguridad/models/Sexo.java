package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "pesex_sexo")
public class Sexo {

    @Id
    @Column(name = "PESEX_CODIGO", length = 1)
    private String codigo;

    @Column(name = "PESEX_DESCRI", length = 50)
    private String descripcion;

    public Sexo() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
