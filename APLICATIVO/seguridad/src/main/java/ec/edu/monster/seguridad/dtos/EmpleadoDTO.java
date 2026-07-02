package ec.edu.monster.seguridad.dtos;

/**
 * DTO para la entidad Empleado.
 *
 * PROPÓSITO: Expone solo los campos esenciales al frontend
 * y resuelve los nombres de los catálogos (Sexo, Estado)
 * para mostrarlos directamente en la tabla sin llamadas extra.
 *
 * FLUJO:
 *   BD → Empleado (códigos FK) → EmpleadoService → EmpleadoDTO (nombres) → JSON → Frontend
 */
public class EmpleadoDTO {

    // ── Identificador ──────────────────────────────────────────────────────
    private String codigo;           // PEEMP_CODIGO  (PK, char 6)

    // ── Datos personales esenciales ────────────────────────────────────────
    private String apellidos;        // PEEMP_APELLI
    private String nombres;          // PEEMP_NOMBRE
    private String cedula;           // PEEMP_CEDULA
    private String email;            // PEEMP_EMAIL
    private String telefono;         // PEEMP_TELEF

    // ── Claves foráneas (para enviar en POST/PUT) ──────────────────────────
    private String sexoCodigo;       // PESEX_CODIGO  → FK pesex_sexo
    private String estadoCodigo;     // PEESE_CODIGO  → FK peese_estemp

    // ── Nombres resueltos (solo lectura, para mostrar en tabla) ───────────
    private String sexoNombre;       // Ej: "Masculino"
    private String estadoNombre;
    private String foto;           // PEEMP_FOTO (nombre del archivo)     // Ej: "Activo"

    // ── Constructor vacío (requerido por Jackson) ──────────────────────────
    public EmpleadoDTO() {}

    /**
     * Constructor completo usado en EmpleadoService.toDTO()
     * para armar el DTO desde la entidad + datos de catálogos.
     */
    public EmpleadoDTO(String codigo,
                       String apellidos,
                       String nombres,
                       String cedula,
                       String email,
                       String telefono,
                       String sexoCodigo,
                       String estadoCodigo,
                       String sexoNombre,
                       String estadoNombre) {
        this.codigo       = codigo;
        this.apellidos    = apellidos;
        this.nombres      = nombres;
        this.cedula       = cedula;
        this.email        = email;
        this.telefono     = telefono;
        this.sexoCodigo   = sexoCodigo;
        this.estadoCodigo = estadoCodigo;
        this.sexoNombre   = sexoNombre;
        this.estadoNombre = estadoNombre;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getSexoCodigo() { return sexoCodigo; }
    public void setSexoCodigo(String sexoCodigo) { this.sexoCodigo = sexoCodigo; }

    public String getEstadoCodigo() { return estadoCodigo; }
    public void setEstadoCodigo(String estadoCodigo) { this.estadoCodigo = estadoCodigo; }

    public String getSexoNombre() { return sexoNombre; }
    public void setSexoNombre(String sexoNombre) { this.sexoNombre = sexoNombre; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public String getEstadoNombre() { return estadoNombre; }
    public void setEstadoNombre(String estadoNombre) { this.estadoNombre = estadoNombre; }
}