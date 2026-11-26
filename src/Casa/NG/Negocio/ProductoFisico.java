package Casa.NG.Negocio;

// ProductoFisico.java
public class ProductoFisico extends Producto {
    private double peso;

    public ProductoFisico(String codigo, String nombre, double precio, double peso) {
        super(codigo, nombre, precio);
        this.peso = peso;
    }

    @Override
    public double calcularCostoAdicional() {
        return peso * 2.50; // Envío por kg
    }

    @Override
    public String mostrarInformacion() {
        return "[Físico] " + super.mostrarInformacion() + " | Peso: " + peso
                + " kg | Adicional: $" + calcularCostoAdicional();
    }
}
