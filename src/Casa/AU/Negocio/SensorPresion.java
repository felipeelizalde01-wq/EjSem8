package Casa.AU.Negocio;

// SensorPresion.java
public class SensorPresion extends Sensor {
    public SensorPresion(String codigo, double lectura) {
        super(codigo, lectura, "bar");
    }

    @Override
    public String interpretarLectura() {
        if (getLectura() > 6.0) {
            return "PELIGRO: Sobrepresión";
        } else if (getLectura() < 1.5) {
            return "AVISO: Baja presión";
        }
        return "Presión estable";
    }

    @Override
    public String mostrarInformacion() {
        return "[Presión] " + super.mostrarInformacion() + " -> " + interpretarLectura();
    }
}