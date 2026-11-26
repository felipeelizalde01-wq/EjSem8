package Casa.NG.Negocio;

// ProductoDigital.java
public class ProductoDigital extends Producto {
    private double tamanoMB;

    public ProductoDigital(String codigo, String nombre, double precio, double tamanoMB) {
        super(codigo, nombre, precio);
        this.tamanoMB = tamanoMB;
    }

    @Override
    public double calcularCostoAdicional() {
        return tamanoMB * 0.01; // Tarifa de almacenamiento/descarga
    }

    @Override
    public String mostrarInformacion() {
        return "[Digital] " + super.mostrarInformacion() + " | Tamaño: " + tamanoMB
                + " MB | Adicional: $" + calcularCostoAdicional();
    }
}