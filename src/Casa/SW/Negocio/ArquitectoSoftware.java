package Casa.SW.Negocio;

// ArquitectoSoftware.java (Desafío)
public class ArquitectoSoftware extends Empleado {
    private int sistemasDisenados;

    public ArquitectoSoftware(String identificacion, String nombre, double salarioBase, int sistemasDisenados) {
        super(identificacion, nombre, salarioBase);
        this.sistemasDisenados = sistemasDisenados;
    }

    @Override
    public double calcularBono() {
        return getSalarioBase() * 0.18 + (sistemasDisenados * 100.0);
    }

    @Override
    public String mostrarInformacion() {
        return "[Arquitecto] " + super.mostrarInformacion() + " | Sistemas: " + sistemasDisenados
                + " | Bono: $" + calcularBono();
    }
}