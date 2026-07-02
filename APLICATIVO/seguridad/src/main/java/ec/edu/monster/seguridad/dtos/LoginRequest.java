package ec.edu.monster.seguridad.dtos;

public class LoginRequest {
    private String codigoEmpleado;
    private String password;

    // Getters y Setters
    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}