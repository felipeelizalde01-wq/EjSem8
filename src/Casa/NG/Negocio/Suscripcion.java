package Casa.NG.Negocio;

// Suscripcion.java (Desafío)
public class Suscripcion extends Producto {
    private int meses;

    public Suscripcion(String codigo, String nombre, double precio, int meses) {
        super(codigo, nombre, precio);
        this.meses = meses;
    }

    @Override
    public double calcularCostoAdicional() {
        return meses * 1.50; // Tarifa administrativa mensual
    }

    @Override
    public String mostrarInformacion() {
        return "[Suscripción] " + super.mostrarInformacion() + " | Meses: " + meses
                + " | Adicional: $" + calcularCostoAdicional();
    }
}