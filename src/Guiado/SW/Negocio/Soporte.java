package Guiado.SW.Negocio;

// Soporte.java (Desafío adicional)
public class Soporte extends Usuario {
    private String turno;

    public Soporte(String username, String correo, String turno) {
        super(username, correo);
        this.turno = turno;
    }

    @Override
    public String obtenerPermisos() {
        return "Gestión de tickets y asistencia a usuarios";
    }

    @Override
    public String mostrarInformacion() {
        return "[Soporte] " + super.mostrarInformacion() + " | Turno: " + turno
                + " | Permisos: " + obtenerPermisos();
    }
}