package ec.edu.monster.seguridad.models;
import jakarta.persistence.*;

@Entity
@Table(name = "ESTADO")
public class Estado {

    @Id
    @Column(name = "Cod_Estado", nullable = false)
    private Integer codEstado;

    @Column(name = "Desc_Estado", length = 50)
    private String descEstado;

    // Constructores
    public Estado() {}

    // Getters y Setters
    public Integer getCodEstado() { return codEstado; }
    public void setCodEstado(Integer codEstado) { this.codEstado = codEstado; }

    public String getDescEstado() { return descEstado; }
    public void setDescEstado(String descEstado) { this.descEstado = descEstado; }
}