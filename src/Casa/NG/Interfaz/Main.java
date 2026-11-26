package Casa.NG.Interfaz;

// Main.java
import Casa.NG.Negocio.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Producto> catalogo = new ArrayList<>();

        // Al menos 2 objetos de cada subtipo con referencia Producto
        Producto p1 = new ProductoFisico("PF01", "Laptop", 900.0, 2.2);
        Producto p2 = new ProductoFisico("PF02", "Silla Ergonómica", 250.0, 12.0);
        Producto p3 = new ProductoDigital("PD01", "Curso Java", 45.0, 850.0);
        Producto p4 = new ProductoDigital("PD02", "Ebook Marketing", 15.0, 40.0);
        Producto p5 = new Servicio("SV01", "Consultoría SEO", 120.0, 4);
        Producto p6 = new Servicio("SV02", "Diseño Logo", 180.0, 6);
        Producto p7 = new Suscripcion("SB01", "Plan Cloud Pro", 30.0, 12); // Desafío

        catalogo.add(p1);
        catalogo.add(p2);
        catalogo.add(p3);
        catalogo.add(p4);
        catalogo.add(p5);
        catalogo.add(p6);
        catalogo.add(p7);

        for (Producto p : catalogo) {
            System.out.println(p.mostrarInformacion());
        }
    }
}
