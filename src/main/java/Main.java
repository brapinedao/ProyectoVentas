import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        try {
            Map<String, String> vendedores = leerVendedores("vendedores.txt");
            Map<String, Producto> productos = leerProductos("productos.txt");

            System.out.println("VENDEDORES");
            vendedores.forEach((k, v) -> System.out.println(k + " | " + v));

            System.out.println("\n PRODUCTOS");
            productos.forEach((k, v) -> System.out.println(k + " | " + v.nombre + " $" + v.precio));

        } catch (Exception e) {
            System.err.println("Error al ejecutar: " + e.getMessage());
        }
    }

    private static Map<String, String> leerVendedores(String fileName) throws IOException {
        Map<String, String> vendedores = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 4) {
                	// tipos de documentos | numero de documento
                    String key = data[0] + " | " + data[1]; 
                    vendedores.put(key, data[2] + " " + data[3]);
                }
            }
        }
        return vendedores;
    }

    private static Map<String, Producto> leerProductos(String fileName) throws IOException {
        Map<String, Producto> productos = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 3) {
                    productos.put(data[0], new Producto(data[0], data[1], Double.parseDouble(data[2])));
                }
            }
        }
        return productos;
    }

    static class Producto {
        String id;
        String nombre;
        double precio;

        Producto(String id, String nombre, double precio) {
            this.id = id;
            this.nombre = nombre;
            this.precio = precio;
        }
    }
}