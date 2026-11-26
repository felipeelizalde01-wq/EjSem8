package Guiado.SW.Negocio;

// Administrador.java
public class Administrador extends Usuario {
    private int nivelAdministracion;

    public Administrador(String username, String correo, int nivelAdministracion) {
        super(username, correo);
        this.nivelAdministracion = nivelAdministracion;
    }

    @Override
    public String obtenerPermisos() {
        return "Control total del sistema (Nivel " + nivelAdministracion + ")";
    }

    @Override
    public String mostrarInformacion() {
        return "[Admin] " + super.mostrarInformacion() + " | Permisos: " + obtenerPermisos();
    }
}