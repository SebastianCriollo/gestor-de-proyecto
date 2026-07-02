package ec.edu.monster.seguridad.models;

import java.io.Serializable;
import java.util.Objects;

public class UsuarioPerfilId implements Serializable {

    private String usuarioCodigo;
    private String perfilCodigo;

    public UsuarioPerfilId() {}

    public UsuarioPerfilId(String usuarioCodigo, String perfilCodigo) {
        this.usuarioCodigo = usuarioCodigo;
        this.perfilCodigo  = perfilCodigo;
    }

    public String getUsuarioCodigo() { return usuarioCodigo; }
    public void setUsuarioCodigo(String usuarioCodigo) { this.usuarioCodigo = usuarioCodigo; }

    public String getPerfilCodigo() { return perfilCodigo; }
    public void setPerfilCodigo(String perfilCodigo) { this.perfilCodigo = perfilCodigo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UsuarioPerfilId that = (UsuarioPerfilId) o;
        return Objects.equals(usuarioCodigo, that.usuarioCodigo) &&
               Objects.equals(perfilCodigo,  that.perfilCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(usuarioCodigo, perfilCodigo);
    }
}