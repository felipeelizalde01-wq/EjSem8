package Guiado.SW.Interfaz;

import Guiado.SW.Negocio.*;

// Main.java
public class Main {
    public static void main(String[] args) {
        Usuario u1 = new Administrador("admin1", "admin@demo.com", 1);
        Usuario u2 = new Desarrollador("dev1", "dev@demo.com", "Java");
        Usuario u3 = new Cliente("cliente1", "cliente@demo.com", "Premium");
        Usuario u4 = new Soporte("soporte1", "soporte@demo.com", "Nocturno"); // Desafío

        SistemaUsuarios sistema = new SistemaUsuarios();
        sistema.agregarUsuario(u1);
        sistema.agregarUsuario(u2);
        sistema.agregarUsuario(u3);
        sistema.agregarUsuario(u4);

        System.out.println("=== USUARIOS REGISTRADOS ===");
        System.out.println(sistema.mostrarUsuarios());

        Usuario buscado = sistema.buscarUsuario("dev1");
        System.out.println("Buscar dev1: " + (buscado != null ? buscado.obtenerPermisos() : "No encontrado"));

        System.out.println("Eliminar cliente1: " + sistema.eliminarUsuario("cliente1"));
        System.out.println("\n=== TRAS ELIMINAR ===");
        System.out.println(sistema.mostrarUsuarios());
    }
}