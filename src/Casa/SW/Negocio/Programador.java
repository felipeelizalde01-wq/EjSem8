package Casa.SW.Negocio;

// Programador.java
public class Programador extends Empleado {
    private int proyectosCompletados;

    public Programador(String identificacion, String nombre, double salarioBase, int proyectosCompletados) {
        super(identificacion, nombre, salarioBase);
        this.proyectosCompletados = proyectosCompletados;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.12 + (proyectosCompletados * 50.0);
    }

    @Override
    public String mostrarInformacion() {
        return "[Programador] " + super.mostrarInformacion() + " | Proyectos: " + proyectosCompletados
                + " | Bono: $" + calcularBono();
    }
}