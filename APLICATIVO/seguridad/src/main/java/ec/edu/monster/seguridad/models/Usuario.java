package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "XEUSU_USUAR")
public class Usuario {

    @Id
    @Column(name = "XEUSU_CODIGO", length = 5)
    private String codigo;

    @Column(name = "XEUSU_NOMUSU", length = 25)
    private String username;

    @Column(name = "XEUSU_PASWD", length = 256)
    private String password;

    @Column(name = "PEEMP_CODIGO", length = 6)
    private String empleadoCodigo;

    @Column(name = "XEEST_CODIGO", length = 1)
    private String estadoCodigo;

    @Column(name = "XEUSU_PIEFIR", length = 100)
    private String piefirma;

    @Column(name = "XEUSU_FECCRE")
    private LocalDateTime fechaCrea;

    @Column(name = "XEUSU_FECMOD")
    private LocalDateTime fechaModi;

    // ── Nuevo campo: indica si el usuario debe cambiar su contraseña ──────
    // true  = primer ingreso, debe cambiar contraseña
    // false = ya cambió, acceso normal
    @Column(name = "XEUSU_PRIMER_ING", nullable = false, columnDefinition = "tinyint(1) DEFAULT 1")
    private boolean primerIngreso = true;

    public Usuario() {}

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getEstadoCodigo() { return estadoCodigo; }
    public void setEstadoCodigo(String estadoCodigo) { this.estadoCodigo = estadoCodigo; }

    public String getPiefirma() { return piefirma; }
    public void setPiefirma(String piefirma) { this.piefirma = piefirma; }

    public LocalDateTime getFechaCrea() { return fechaCrea; }
    public void setFechaCrea(LocalDateTime fechaCrea) { this.fechaCrea = fechaCrea; }

    public LocalDateTime getFechaModi() { return fechaModi; }
    public void setFechaModi(LocalDateTime fechaModi) { this.fechaModi = fechaModi; }

    public boolean isPrimerIngreso() { return primerIngreso; }
    public void setPrimerIngreso(boolean primerIngreso) { this.primerIngreso = primerIngreso; }
}