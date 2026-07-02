package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "xeopc_opcion")
public class Opcion {

    @Id
    @Column(name = "XEOPC_CODIGO", length = 4)
    private String codigo;

    @Column(name = "XEOPC_DESCRI", length = 100)
    private String descripcion;

    @Column(name = "XEOPC_URL", length = 200)
    private String url;

    @Column(name = "XESIS_CODIGO", length = 3)
    private String sistemaCodigo;

    public Opcion() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getSistemaCodigo() { return sistemaCodigo; }
    public void setSistemaCodigo(String sistemaCodigo) { this.sistemaCodigo = sistemaCodigo; }
}