package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "PECAR_CARGO")
@IdClass(CargoId.class)
public class Cargo {

    @Id
    @Column(name = "PEEMP_CODIGO", length = 6)
    private String empleadoCodigo;

    @Id
    @Column(name = "PEDEP_CODIGO", length = 3)
    private String departamentoCodigo;

    @Column(name = "PECAR_DESCRI", length = 30)
    private String descripcion;

    @Column(name = "PECAR_FCHINI")
    private LocalDate fechaInicio;

    @Column(name = "PECAR_FCHFIN")
    private LocalDate fechaFin;

    public Cargo() {}

    // Getters y Setters
    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getDepartamentoCodigo() { return departamentoCodigo; }
    public void setDepartamentoCodigo(String departamentoCodigo) { this.departamentoCodigo = departamentoCodigo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
}