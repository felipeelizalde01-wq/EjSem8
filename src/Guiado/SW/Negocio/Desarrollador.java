package Guiado.SW.Negocio;

// Desarrollador.java
public class Desarrollador extends Usuario {
    private String lenguajePrincipal;

    public Desarrollador(String username, String correo, String lenguajePrincipal) {
        super(username, correo);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public String obtenerPermisos() {
        return "Acceso a repositorios, commits y entorno de pruebas";
    }

    @Override
    public String mostrarInformacion() {
        return "[Dev] " + super.mostrarInformacion() + " | Lenguaje: " + lenguajePrincipal
                + " | Permisos: " + obtenerPermisos();
    }
}