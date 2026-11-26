package Guiado.SW.Negocio;

// Cliente.java
public class Cliente extends Usuario {
    private String plan;

    public Cliente(String username, String correo, String plan) {
        super(username, correo);
        this.plan = plan;
    }

    @Override
    public String obtenerPermisos() {
        return "Consulta de pedidos y perfil propio";
    }

    @Override
    public String mostrarInformacion() {
        return "[Cliente] " + super.mostrarInformacion() + " | Plan: " + plan
                + " | Permisos: " + obtenerPermisos();
    }
}