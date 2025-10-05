import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        try {
            Map<String, String> sellers = readSellers("vendedores.txt");
            Map<String, Product> products = readProducts("productos.txt");
            Map<String, Double> salesBySeller = new HashMap<>();
            Map<String, Integer> salesByProduct = new HashMap<>();

            File folder = new File(".");
            File[] salesFiles = folder.listFiles((dir, name) -> name.startsWith("ventas_"));

            if (salesFiles != null) {
                for (File file : salesFiles) {
                    processSales(file, sellers, products, salesBySeller, salesByProduct);
                }
            }

            generateSellerReport(salesBySeller);
            generateProductReport(products, salesByProduct);

            System.out.println("Reports generated successfully.");
        } catch (Exception e) {
            System.err.println("Error generating reports: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Map<String, String> readSellers(String fileName) throws IOException {
        Map<String, String> sellers = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 4) {
                    String key = data[0] + ";" + data[1];
                    sellers.put(key, data[2] + " " + data[3]);
                }
            }
        }
        return sellers;
    }

    private static Map<String, Product> readProducts(String fileName) throws IOException {
        Map<String, Product> products = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length == 3) {
                    products.put(data[0], new Product(data[0], data[1], Double.parseDouble(data[2])));
                }
            }
        }
        return products;
    }

    private static void processSales(File file, Map<String, String> sellers,
            Map<String, Product> products, Map<String, Double> salesBySeller,
            Map<String, Integer> salesByProduct) throws IOException {

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String sellerId = br.readLine();
            if (sellerId == null) return;

            String sellerName = sellers.getOrDefault(sellerId, "Unknown");

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(";");
                if (data.length >= 2) {
                    String productId = data[0];
                    int quantity = Integer.parseInt(data[1]);

                    Product product = products.get(productId);
                    if (product != null) {
                        double totalSale = product.price * quantity;

                        salesBySeller.put(sellerName,
                                salesBySeller.getOrDefault(sellerName, 0.0) + totalSale);

                        salesByProduct.put(productId,
                                salesByProduct.getOrDefault(productId, 0) + quantity);
                    }
                }
            }
        }
    }

    private static void generateSellerReport(Map<String, Double> salesBySeller) throws IOException {
        List<Map.Entry<String, Double>> sortedList = salesBySeller.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .collect(Collectors.toList());

        try (PrintWriter writer = new PrintWriter(new FileWriter("seller_report.csv"))) {
            writer.println("Seller;Total Revenue");
            for (Map.Entry<String, Double> entry : sortedList) {
                writer.println(entry.getKey() + ";" + String.format("%.2f", entry.getValue()));
            }
        }
    }

    private static void generateProductReport(Map<String, Product> products,
            Map<String, Integer> salesByProduct) throws IOException {
        List<Map.Entry<String, Integer>> sortedList = salesByProduct.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .collect(Collectors.toList());

        try (PrintWriter writer = new PrintWriter(new FileWriter("product_report.csv"))) {
            writer.println("Product;Price;Quantity Sold");
            for (Map.Entry<String, Integer> entry : sortedList) {
                Product p = products.get(entry.getKey());
                if (p != null) {
                    writer.println(p.name + ";" + p.price + ";" + entry.getValue());
                }
            }
        }
    }

    static class Product {
        String id;
        String name;
        double price;

        Product(String id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }
}