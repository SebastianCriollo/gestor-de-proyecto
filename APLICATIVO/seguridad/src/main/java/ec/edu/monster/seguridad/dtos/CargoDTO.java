package ec.edu.monster.seguridad.dtos;

import java.time.LocalDate;

/**
 * DTO (Data Transfer Object) para la entidad Cargo.
 *
 * PROPÓSITO: La entidad Cargo solo almacena códigos (FK).
 * Este DTO resuelve los nombres completos de Empleado y Departamento
 * para que el frontend pueda mostrarlos directamente en la tabla,
 * sin necesidad de hacer llamadas adicionales a la API.
 *
 * FLUJO:
 *   BD → Cargo (códigos) → CargoService → CargoDTO (nombres) → JSON → Frontend
 */
public class CargoDTO {

    // ── Llave compuesta (ambos campos son necesarios para editar/eliminar) ──
    private String empleadoCodigo;       // PEEMP_CODIGO  (FK → EMPLEADO)
    private String departamentoCodigo;   // PEDEP_CODIGO  (FK → PEDEP_DEPAR)

    // ── Nombres resueltos (solo lectura, para mostrar en tabla) ──
    private String empleadoNombre;       // Apellidos + Nombres del empleado
    private String departamentoNombre;   // Descripción del departamento

    // ── Datos propios del cargo ──
    private String descripcion;          // PECAR_DESCRI
    private LocalDate fechaInicio;       // PECAR_FCHINI
    private LocalDate fechaFin;          // PECAR_FCHFIN

    // ── Constructor vacío (requerido por Jackson para serialización) ──
    public CargoDTO() {}

    /**
     * Constructor completo usado en CargoService para armar
     * el DTO desde la entidad + datos de Empleado y Departamento.
     */
    public CargoDTO(String empleadoCodigo,
                    String departamentoCodigo,
                    String empleadoNombre,
                    String departamentoNombre,
                    String descripcion,
                    LocalDate fechaInicio,
                    LocalDate fechaFin) {
        this.empleadoCodigo      = empleadoCodigo;
        this.departamentoCodigo  = departamentoCodigo;
        this.empleadoNombre      = empleadoNombre;
        this.departamentoNombre  = departamentoNombre;
        this.descripcion         = descripcion;
        this.fechaInicio         = fechaInicio;
        this.fechaFin            = fechaFin;
    }

    // ── Getters y Setters ──────────────────────────────────────────────────

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) {
        this.empleadoCodigo = empleadoCodigo;
    }

    public String getDepartamentoCodigo() { return departamentoCodigo; }
    public void setDepartamentoCodigo(String departamentoCodigo) {
        this.departamentoCodigo = departamentoCodigo;
    }

    public String getEmpleadoNombre() { return empleadoNombre; }
    public void setEmpleadoNombre(String empleadoNombre) {
        this.empleadoNombre = empleadoNombre;
    }

    public String getDepartamentoNombre() { return departamentoNombre; }
    public void setDepartamentoNombre(String departamentoNombre) {
        this.departamentoNombre = departamentoNombre;
    }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }
}