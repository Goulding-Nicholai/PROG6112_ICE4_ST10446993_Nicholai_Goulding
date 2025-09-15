import java.io.*;
import java.util.ArrayList;

public class StockManager {
    
    public static void main(String[] args) {
        // Create and write to the file
        writeStockData();
        
        // Read from the file and display in tabular format
        readAndDisplayStockData();
    }
    
    public static void writeStockData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Stock.txt"))) {
            // Write the data exactly as specified
            writer.println("Bread  13    17.99");
            writer.println("Milk    56    24.95");
            writer.println("Salt    10    5.99");
            writer.println("Soap   78    12.30");
            
            System.out.println("Data successfully written to Stock.txt");
            
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    
    public static void readAndDisplayStockData() {
        ArrayList<String> products = new ArrayList<>();
        ArrayList<Integer> quantity = new ArrayList<>();
        ArrayList<Double> price = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader("Stock.txt"))) {
            String line;
            
            while ((line = reader.readLine()) != null) {
                // Split the line by multiple spaces to separate the data
                String[] parts = line.split("\\s+");
                
                if (parts.length >= 3) {
                    // Extract product name (first word)
                    String productName = parts[0];
                    
                    // Extract quantity (second element)
                    int qty = Integer.parseInt(parts[1]);
                    
                    // Extract price (third element)
                    double prc = Double.parseDouble(parts[2]);
                    
                    // Add to parallel arrays
                    products.add(productName);
                    quantity.add(qty);
                    price.add(prc);
                }
            }
            
            // Display the data in tabular format
            displayTable(products, quantity, price);
            
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error parsing number: " + e.getMessage());
        }
    }
    
    public static void displayTable(ArrayList<String> products, ArrayList<Integer> quantity, ArrayList<Double> price) {
        System.out.println("\nStock Data from File:");
        System.out.println("=========================================");
        System.out.printf("%-15s %-10s %-10s%n", "Product Name", "Quantity", "Price");
        System.out.println("-----------------------------------------");
        
        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%-15s %-10d R%-9.2f%n", 
                             products.get(i), 
                             quantity.get(i), 
                             price.get(i));
        }
        
        System.out.println("=========================================");
        
        // Display additional information
        System.out.println("\nTotal number of products: " + products.size());
    }
}