package ec.edu.monster.seguridad.dtos;

public class RegistroRequest {
    private String codigoEmpleado;
    private String password;
    private String piefirma;

    // Getters y Setters
    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getPiefirma() { return piefirma; }
    public void setPiefirma(String piefirma) { this.piefirma = piefirma; }
}