package Casa.AU.Negocio;

// SensorNivel.java
public class SensorNivel extends Sensor {
    public SensorNivel(String codigo, double lectura) {
        super(codigo, lectura, "%");
    }

    @Override
    public String interpretarLectura() {
        if (getLectura() >= 90.0) {
            return "ALERTA: Tanque casi lleno";
        } else if (getLectura() <= 15.0) {
            return "ALERTA: Nivel crítico bajo";
        }
        return "Nivel adecuado";
    }

    @Override
    public String mostrarInformacion() {
        return "[Nivel] " + super.mostrarInformacion() + " -> " + interpretarLectura();
    }
}