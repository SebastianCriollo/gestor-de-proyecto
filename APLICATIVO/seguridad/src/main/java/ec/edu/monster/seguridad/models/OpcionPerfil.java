package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "xeopc_perfil")
@IdClass(OpcionPerfilId.class)
public class OpcionPerfil {

    @Id
    @Column(name = "XEOPC_CODIGO", length = 4)
    private String opcionCodigo;

    @Id
    @Column(name = "XEPER_CODIGO", length = 3)
    private String perfilCodigo;

    public OpcionPerfil() {}

    public OpcionPerfil(String opcionCodigo, String perfilCodigo) {
        this.opcionCodigo = opcionCodigo;
        this.perfilCodigo = perfilCodigo;
    }

    public String getOpcionCodigo() { return opcionCodigo; }
    public void setOpcionCodigo(String opcionCodigo) { this.opcionCodigo = opcionCodigo; }

    public String getPerfilCodigo() { return perfilCodigo; }
    public void setPerfilCodigo(String perfilCodigo) { this.perfilCodigo = perfilCodigo; }
}