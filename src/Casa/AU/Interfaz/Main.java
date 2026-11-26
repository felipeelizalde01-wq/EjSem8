package Casa.AU.Interfaz;


// Main.java
import Casa.AU.Negocio.Sensor;
import Casa.AU.Negocio.SensorNivel;
import Casa.AU.Negocio.SensorPresion;
import Casa.AU.Negocio.SensorTemperatura;

import java.util.ArrayList;

public class Main {
    // Desafío: método que recibe ArrayList<Sensor> y retorna un String con todas las interpretaciones
    public static String generarReporteInterpretaciones(ArrayList<Sensor> sensores) {
        String resultado = "";
        for (Sensor s : sensores) {
            resultado += s.mostrarInformacion() + "\n";
        }
        return resultado;
    }

    public static void main(String[] args) {
        Sensor s1 = new SensorTemperatura("ST01", 85.4);
        Sensor s2 = new SensorPresion("SP01", 4.2);
        Sensor s3 = new SensorNivel("SN01", 12.0);

        ArrayList<Sensor> sensores = new ArrayList<>();
        sensores.add(s1);
        sensores.add(s2);
        sensores.add(s3);

        System.out.println("=== REPORTE DE SENSORES ===");
        System.out.println(generarReporteInterpretaciones(sensores));
    }
}
