package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "peemp_emple")          // ← nombre real en BD (antes era "EMPLEADO")
public class Empleado {

    @Id
    @Column(name = "PEEMP_CODIGO", length = 6, nullable = false)
    private String codigo;             // ← antes era "codigoEmplea" / "CodigoEmplea"

    @Column(name = "PEEMP_APELLI", length = 50)
    private String apellidos;          // ← antes era "Apellidos"

    @Column(name = "PEEMP_NOMBRE", length = 50)
    private String nombres;            // ← antes era "Nombres"

    @Column(name = "PEEMP_FECNAC")
    private LocalDate fechaNacimiento;

    @Column(name = "PEEMP_FECSAL")
    private LocalDate fechaSalida;

    @Column(name = "PEEMP_DIREC", length = 200)
    private String direccion;

    @Column(name = "PEEMP_TELEF", length = 15)
    private String telefono;

    @Column(name = "PEEMP_EMAIL", length = 100)
    private String email;

    @Column(name = "PEEMP_CEDULA", length = 10)
    private String cedula;

    @Column(name = "PEEMP_PASAPO", length = 15)
    private String pasaporte;

    @Column(name = "PEEMP_FOTO", length = 100)
    private String foto;

    // PEEMP_CARFAM decimal(3,0) NOT NULL → 0 como valor neutro
    @Column(name = "PEEMP_CARFAM", nullable = false, precision = 3, scale = 0)
    private java.math.BigDecimal cargaFamiliar = java.math.BigDecimal.ZERO;

    // DISCAPA es BLOB NOT NULL en el DDL → byte[] vacío como valor neutro
    @Column(name = "DISCAPA", nullable = false)
    private byte[] discapa = new byte[0];

    // Claves foráneas como Strings (igual que en el DDL: char)
    @Column(name = "PESEX_CODIGO", length = 1)
    private String sexoCodigo;

    @Column(name = "PEESE_CODIGO", length = 2)
    private String estadoCodigo;

    @Column(name = "FEINCI_CODIGO", length = 5)
    private String incidenciaCodigo;

    @Column(name = "PEUBI_CODIGO", length = 5)
    private String ubicacionCodigo;

    // Constructor
    public Empleado() {}

    // ── Getters y Setters ─────────────────────────────────────────────────

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getPasaporte() { return pasaporte; }
    public void setPasaporte(String pasaporte) { this.pasaporte = pasaporte; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public String getSexoCodigo() { return sexoCodigo; }
    public void setSexoCodigo(String sexoCodigo) { this.sexoCodigo = sexoCodigo; }

    public String getEstadoCodigo() { return estadoCodigo; }
    public void setEstadoCodigo(String estadoCodigo) { this.estadoCodigo = estadoCodigo; }

    public String getIncidenciaCodigo() { return incidenciaCodigo; }
    public void setIncidenciaCodigo(String incidenciaCodigo) { this.incidenciaCodigo = incidenciaCodigo; }

    public String getUbicacionCodigo() { return ubicacionCodigo; }
    public void setUbicacionCodigo(String ubicacionCodigo) { this.ubicacionCodigo = ubicacionCodigo; }

    public java.math.BigDecimal getCargaFamiliar() { return cargaFamiliar; }
    public void setCargaFamiliar(java.math.BigDecimal cargaFamiliar) { this.cargaFamiliar = cargaFamiliar; }

    public byte[] getDiscapa() { return discapa; }
    public void setDiscapa(byte[] discapa) { this.discapa = discapa; }
}