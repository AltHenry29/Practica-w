package src.servicio;

import src.modelo.Producto;
import java.util.ArrayList;

public class ProductoService {
    public static ArrayList<Producto> productos = new ArrayList<>();

    static {
        productos.add(new Producto("P001", "Perro Bulldog", 350.00, 5));
        productos.add(new Producto("P002", "Gato Siamés", 120.00, 3));
        productos.add(new Producto("P003", "Peces Tropicales", 30.00, 20));
        productos.add(new Producto("P004", "Hámster", 15.00, 10));
    }

    public static Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }
}
