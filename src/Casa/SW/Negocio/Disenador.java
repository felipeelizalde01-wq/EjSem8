package Casa.SW.Negocio;

// Disenador.java
public class Disenador extends Empleado {
    private String herramientaPrincipal;

    public Disenador(String identificacion, String nombre, double salarioBase, String herramientaPrincipal) {
        super(identificacion, nombre, salarioBase);
        this.herramientaPrincipal = herramientaPrincipal;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.11;
    }

    @Override
    public String mostrarInformacion() {
        return "[Diseñador] " + super.mostrarInformacion() + " | Herramienta: " + herramientaPrincipal
                + " | Bono: $" + calcularBono();
    }
}