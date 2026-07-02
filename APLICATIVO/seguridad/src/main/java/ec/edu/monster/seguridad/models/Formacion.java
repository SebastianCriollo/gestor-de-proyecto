package ec.edu.monster.seguridad.models;

import jakarta.persistence.*;

@Entity
@Table(name = "pefor_formac")
@IdClass(FormacionId.class)
public class Formacion {

    @Id
    @Column(name = "PEEMP_CODIGO", length = 6)
    private String empleadoCodigo;

    @Id
    @Column(name = "PEFOR_TITULO", length = 100)
    private String titulo;

    @Column(name = "PEFOR_INSTIT", length = 100)
    private String institucion;

    @Column(name = "PEFOR_NIVEL", length = 30)
    private String nivel;           // Primaria / Secundaria / Superior / Posgrado

    @Column(name = "PEFOR_ANIO")
    private Integer anio;

    public Formacion() {}

    public String getEmpleadoCodigo() { return empleadoCodigo; }
    public void setEmpleadoCodigo(String empleadoCodigo) { this.empleadoCodigo = empleadoCodigo; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getInstitucion() { return institucion; }
    public void setInstitucion(String institucion) { this.institucion = institucion; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public Integer getAnio() { return anio; }
    public void setAnio(Integer anio) { this.anio = anio; }
}