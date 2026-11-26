package Casa.SW.Interfaz;

import Casa.SW.Negocio.*;

// Main.java
public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Programador("E01", "Ana Torres", 1800.0, 3);
        Empleado e2 = new Tester("E02", "Luis Vega", 1400.0, 40);
        Empleado e3 = new Disenador("E03", "Sofía Cruz", 1500.0, "Figma");
        Empleado e4 = new ArquitectoSoftware("E04", "Carlos Mora", 2600.0, 2); // Desafío

        EmpresaSoftware empresa = new EmpresaSoftware();
        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);
        empresa.agregarEmpleado(e4);

        System.out.println("=== EMPLEADOS ===");
        System.out.println(empresa.mostrarEmpleados());
        System.out.println("Total de bonos: $" + empresa.calcularTotalBonos());
    }
}