package ec.edu.monster.seguridad.models;

import java.io.Serializable;
import java.util.Objects;

public class OpcionPerfilId implements Serializable {

    private String opcionCodigo;
    private String perfilCodigo;

    public OpcionPerfilId() {}

    public OpcionPerfilId(String opcionCodigo, String perfilCodigo) {
        this.opcionCodigo = opcionCodigo;
        this.perfilCodigo = perfilCodigo;
    }

    public String getOpcionCodigo() { return opcionCodigo; }
    public void setOpcionCodigo(String opcionCodigo) { this.opcionCodigo = opcionCodigo; }

    public String getPerfilCodigo() { return perfilCodigo; }
    public void setPerfilCodigo(String perfilCodigo) { this.perfilCodigo = perfilCodigo; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OpcionPerfilId that = (OpcionPerfilId) o;
        return Objects.equals(opcionCodigo, that.opcionCodigo) &&
               Objects.equals(perfilCodigo, that.perfilCodigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(opcionCodigo, perfilCodigo);
    }
}