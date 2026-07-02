package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "xeusu_perfil")
@IdClass(UsuarioPerfilId.class)
public class UsuarioPerfil {

    @Id
    @Column(name = "XEUSU_CODIGO", length = 5)
    private String usuarioCodigo;

    @Id
    @Column(name = "XEPER_CODIGO", length = 3)
    private String perfilCodigo;

    public UsuarioPerfil() {}

    public UsuarioPerfil(String usuarioCodigo, String perfilCodigo) {
        this.usuarioCodigo = usuarioCodigo;
        this.perfilCodigo  = perfilCodigo;
    }

    public String getUsuarioCodigo() { return usuarioCodigo; }
    public void setUsuarioCodigo(String usuarioCodigo) { this.usuarioCodigo = usuarioCodigo; }

    public String getPerfilCodigo() { return perfilCodigo; }
    public void setPerfilCodigo(String perfilCodigo) { this.perfilCodigo = perfilCodigo; }
}