package Casa.AU.Negocio;

// Sensor.java
public class Sensor {
    private String codigo;
    private double lectura;
    private String unidad;

    public Sensor(String codigo, double lectura, String unidad) {
        this.codigo = codigo;
        this.lectura = lectura;
        this.unidad = unidad;
    }

    public String getCodigo() { return codigo; }
    public double getLectura() { return lectura; }
    public String getUnidad() { return unidad; }

    public String interpretarLectura() {
        return "Lectura registrada sin criterio específico";
    }

    public String mostrarInformacion() {
        return codigo + " | Lectura: " + lectura + " " + unidad;
    }
}