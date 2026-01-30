package src.modelo;

public class Usuario {
    private String nombre;
    private String usuario;
    private String password;
    private String rol; // ADMIN, SUPERVISOR, VENTAS
    private int ventasRealizadas = 0;

    public Usuario(String nombre, String usuario, String password, String rol) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
    }

    // GETTERS Y SETTERS
    public String getNombre() { return nombre; }
    public String getUsuario() { return usuario; }
    public String getPassword() { return password; }
    public String getRol() { return rol; }
    public int getVentasRealizadas() { return ventasRealizadas; }
    public void incrementarVentas() { ventasRealizadas++; }

    public void setRol(String rol) { this.rol = rol; }
}

