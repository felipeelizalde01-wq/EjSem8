package Casa.SW.Negocio;

// EmpresaSoftware.java
import java.util.ArrayList;

public class EmpresaSoftware {
    private ArrayList<Empleado> empleados;

    public EmpresaSoftware() {
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        if (empleado != null) {
            empleados.add(empleado);
        }
    }

    public double calcularTotalBonos() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularBono();
        }
        return total;
    }

    public String mostrarEmpleados() {
        if (empleados.isEmpty()) {
            return "No hay empleados registrados.";
        }
        String resultado = "";
        for (Empleado e : empleados) {
            resultado += e.mostrarInformacion() + "\n";
        }
        return resultado;
    }
}