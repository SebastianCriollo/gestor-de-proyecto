package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "xeperfil_perfil")
public class Perfil {

    @Id
    @Column(name = "XEPER_CODIGO", length = 3)
    private String codigo;

    @Column(name = "XEPER_DESCRI", length = 50)
    private String descripcion;

    public Perfil() {}

    public Perfil(String codigo, String descripcion) {
        this.codigo      = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}