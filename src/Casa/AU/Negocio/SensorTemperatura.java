package Casa.AU.Negocio;

// SensorTemperatura.java
public class SensorTemperatura extends Sensor {
    public SensorTemperatura(String codigo, double lectura) {
        super(codigo, lectura, "°C");
    }

    @Override
    public String interpretarLectura() {
        if (getLectura() > 80.0) {
            return "ALERTA: Sobrecalentamiento";
        } else if (getLectura() < 10.0) {
            return "ALERTA: Temperatura muy baja";
        }
        return "Temperatura en rango normal";
    }

    @Override
    public String mostrarInformacion() {
        return "[Temperatura] " + super.mostrarInformacion() + " -> " + interpretarLectura();
    }
}