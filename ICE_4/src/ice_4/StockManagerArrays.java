import java.io.*;
import java.util.Scanner;

public class StockManagerArrays {
    
    public static void main(String[] args) {
        // Create and write to the file
        writeStockData();
        
        // Read from the file and display in tabular format
        readAndDisplayStockData();
    }
    
    public static void writeStockData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("Stock.txt"))) {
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
        String[] products = new String[4];
        int[] quantity = new int[4];
        double[] price = new double[4];
        int count = 0;
        
        try (Scanner fileScanner = new Scanner(new File("Stock.txt"))) {
            
            while (fileScanner.hasNextLine() && count < 4) {
                String line = fileScanner.nextLine();
                Scanner lineScanner = new Scanner(line);
                
                if (lineScanner.hasNext()) {
                    products[count] = lineScanner.next();
                    
                    if (lineScanner.hasNextInt()) {
                        quantity[count] = lineScanner.nextInt();
                    }
                    
                    if (lineScanner.hasNextDouble()) {
                        price[count] = lineScanner.nextDouble();
                    }
                    
                    count++;
                }
                lineScanner.close();
            }
            
            // Display the data in tabular format
            displayTable(products, quantity, price, count);
            
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
    
    public static void displayTable(String[] products, int[] quantity, double[] price, int count) {
        System.out.println("\nStock Data from File:");
        System.out.println("=========================================");
        System.out.printf("%-15s %-10s %-10s%n", "Product Name", "Quantity", "Price");
        System.out.println("-----------------------------------------");
        
        for (int i = 0; i < count; i++) {
            System.out.printf("%-15s %-10d R%-9.2f%n", 
                             products[i], 
                             quantity[i], 
                             price[i]);
        }
        
        System.out.println("=========================================");
    }
}