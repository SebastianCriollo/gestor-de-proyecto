package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "SISTEMA")
public class Sistema {

    @Id
    @Column(name = "Cod_Sistema", nullable = false)
    private Integer codSistema;

    @Column(name = "Desc_Sistema", length = 100)
    private String descSistema;

    public Sistema() {}

    public Integer getCodSistema() { return codSistema; }
    public void setCodSistema(Integer codSistema) { this.codSistema = codSistema; }

    public String getDescSistema() { return descSistema; }
    public void setDescSistema(String descSistema) { this.descSistema = descSistema; }
}