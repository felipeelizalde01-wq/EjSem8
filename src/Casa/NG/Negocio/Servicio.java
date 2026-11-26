package Casa.NG.Negocio;

// Servicio.java
public class Servicio extends Producto {
    private int horas;

    public Servicio(String codigo, String nombre, double precio, int horas) {
        super(codigo, nombre, precio);
        this.horas = horas;
    }

    @Override
    public double calcularCostoAdicional() {
        return horas * 5.0; // Recargo operativo por hora
    }

    @Override
    public String mostrarInformacion() {
        return "[Servicio] " + super.mostrarInformacion() + " | Duración: " + horas
                + "h | Adicional: $" + calcularCostoAdicional();
    }
}