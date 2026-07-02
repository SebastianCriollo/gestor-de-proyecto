package ec.edu.monster.seguridad.dtos;

/**
 * DTO para representar un usuario en el contexto de asignación a perfil.
 * Usado por la vista dual-list de asignar-perfil.html
 */
public class UsuarioPerfilDTO {

    private String usuarioCodigo;   // XEUSU_CODIGO
    private String usuarioNombre;   // XEUSU_NOMUSU (username)
    private String perfilCodigo;    // XEPER_CODIGO (null si no asignado)

    public UsuarioPerfilDTO() {}

    public UsuarioPerfilDTO(String usuarioCodigo, String usuarioNombre, String perfilCodigo) {
        this.usuarioCodigo = usuarioCodigo;
        this.usuarioNombre = usuarioNombre;
        this.perfilCodigo  = perfilCodigo;
    }

    public String getUsuarioCodigo() { return usuarioCodigo; }
    public void setUsuarioCodigo(String usuarioCodigo) { this.usuarioCodigo = usuarioCodigo; }

    public String getUsuarioNombre() { return usuarioNombre; }
    public void setUsuarioNombre(String usuarioNombre) { this.usuarioNombre = usuarioNombre; }

    public String getPerfilCodigo() { return perfilCodigo; }
    public void setPerfilCodigo(String perfilCodigo) { this.perfilCodigo = perfilCodigo; }
}