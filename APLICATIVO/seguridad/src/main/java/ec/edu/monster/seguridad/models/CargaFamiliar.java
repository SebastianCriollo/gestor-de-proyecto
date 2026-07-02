package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "pecaf_carfam")
@IdClass(CargaFamiliarId.class)
public class CargaFamiliar {

    @Id
    @Column(name = "PEEMP_CODIGO", length = 6)
    private String empleadoCodigo;

    @Id
    @Column(name = "PECAF_NOMBRE", length = 100)
    private String nombre;

    @Column(name = "PECAF_PARENT", length = 30)
    private String parentesco;      // Hijo / Cónyuge / Padre / Madre / etc.

    @Column(name = "PECAF_FECNAC")
    private LocalDate fechaNacimiento;

    @Column(name = "PECAF_DISCAP")
    private Boolean discapacidad = false;

    public CargaFamiliar() {}

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getParentesco() { return parentesco; }
    public void setParentesco(String parentesco) { this.parentesco = parentesco; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Boolean getDiscapacidad() { return discapacidad; }
    public void setDiscapacidad(Boolean discapacidad) { this.discapacidad = discapacidad; }
}