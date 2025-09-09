package co.edu.poligran.conceptos;
import java.io.*;
import java.util.*;

public class GenerateInfoFiles {

	private static final Random random = new Random();

    public static void main(String[] args) {
        try {
            createProductsFile(10); 
            createSalesManInfoFile(5); 
            createSalesMenFile(15, "CarlosPerez", 123456789L); 
            createSalesMenFile(12, "MariaLopez", 987654321L);

            System.out.println("Archivos generados exitosamente ✅");
        } catch (Exception e) {
            System.err.println("Error al generar archivos: " + e.getMessage());
        }
    }


    public static void createProductsFile(int productsCount) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter("productos.txt"))) {
            for (int i = 1; i <= productsCount; i++) {
                String id = "P" + i;
                String name = "Producto" + i;
                double price = 1000 + random.nextInt(9000); 
                writer.println(id + ";" + name + ";" + price);
            }
        }
    }


    public static void createSalesManInfoFile(int salesmanCount) throws IOException {
        String[] nombres = {"Carlos", "Ana", "Luis", "Maria", "Pedro", "Lucia"};
        String[] apellidos = {"Perez", "Gomez", "Rodriguez", "Lopez", "Fernandez", "Martinez"};

        try (PrintWriter writer = new PrintWriter(new FileWriter("vendedores.txt"))) {
            for (int i = 1; i <= salesmanCount; i++) {
                String tipoDoc = "CC";
                long numDoc = 10000000L + random.nextInt(90000000);
                String nombre = nombres[random.nextInt(nombres.length)];
                String apellido = apellidos[random.nextInt(apellidos.length)];
                writer.println(tipoDoc + ";" + numDoc + ";" + nombre + ";" + apellido);
            }
        }
    }


    public static void createSalesMenFile(int randomSalesCount, String name, long id) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter("ventas_" + name + ".txt"))) {
            writer.println("CC;" + id);
            for (int i = 1; i <= randomSalesCount; i++) {
                String productId = "P" + (1 + random.nextInt(10)); 
                int cantidad = 1 + random.nextInt(5);
                writer.println(productId + ";" + cantidad + ";");
            }
        }
    }

}
