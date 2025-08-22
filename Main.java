import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String file = "transactions.csv";
        String line;
        
        // Create sample CSV file if it doesn't exist
        createSampleCSV(file);
        
        System.out.println("Fraud Detection System (Simple Rule-Based)");
        System.out.println("==========================================");
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String header = br.readLine(); // Skip header line
            System.out.println("Processing file: " + file);
            System.out.println("Header: " + header);
            System.out.println("==========================================");
            
            int totalTransactions = 0;
            int fraudulentCount = 0;
            
            while ((line = br.readLine()) != null) {
                // Skip empty lines
                if (line.trim().isEmpty()) {
                    continue;
                }
                
                try {
                    String[] data = line.split(",");
                    
                    // Validate we have enough columns
                    if (data.length < 4) {
                        System.err.println("⚠️ Invalid data format: " + line);
                        continue;
                    }
                    
                    String name = data[0].trim();
                    int age = Integer.parseInt(data[1].trim());
                    double income = Double.parseDouble(data[2].trim());
                    String creditHistory = data[3].trim();
                    
                    boolean isFraud = detectFraud(age, income, creditHistory);
                    totalTransactions++;
                    
                    if (isFraud) {
                        fraudulentCount++;
                        System.out.println(name + " ⚠️  Fraudulent Transaction Detected " +
                                         "(Age: " + age + ", Income: $" + String.format("%.2f", income) + 
                                         ", Credit: " + creditHistory + ")");
                    } else {
                        System.out.println(name + " ✅ Safe Transaction " +
                                         "(Age: " + age + ", Income: $" + String.format("%.2f", income) + 
                                         ", Credit: " + creditHistory + ")");
                    }
                } catch (NumberFormatException e) {
                    System.err.println("⚠️ Error parsing data: " + line + " - " + e.getMessage());
                }
            }
            
            System.out.println("==========================================");
            System.out.println("Summary:");
            System.out.println("Total Transactions: " + totalTransactions);
            System.out.println("Fraudulent Transactions: " + fraudulentCount);
            System.out.println("Safe Transactions: " + (totalTransactions - fraudulentCount));
            System.out.println("Fraud Rate: " + String.format("%.2f", 
                             (fraudulentCount * 100.0 / totalTransactions)) + "%");
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Simple fraud detection rules
     * @param age Customer age
     * @param income Customer income
     * @param creditHistory Customer credit history (Good, Fair, Bad)
     * @return true if fraud is detected, false otherwise
     */
    public static boolean detectFraud(int age, double income, String creditHistory) {
        // Rule 1: Low income with bad credit history
        if (income < 30000 && creditHistory.equalsIgnoreCase("Bad")) {
            return true;
        }
        
        // Rule 2: Young age with bad credit history
        if (age < 25 && creditHistory.equalsIgnoreCase("Bad")) {
            return true;
        }
        
        // Rule 3: Extremely low income regardless of other factors
        if (income < 15000) {
            return true;
        }
        
        // Rule 4: Suspicious combination: very young with very high income
        if (age < 22 && income > 100000) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Creates a sample CSV file for testing if it doesn't exist
     * @param filename Name of the CSV file to create
     */
    private static void createSampleCSV(String filename) {
        File file = new File(filename);
        
        if (!file.exists()) {
            System.out.println("Creating sample CSV file: " + filename);
            
            try (FileWriter writer = new FileWriter(filename)) {
                // Write header
                writer.write("Name,Age,Income,CreditHistory\n");
                
                // Write sample java
                writer.write("John Smith,28,45000,Good\n");
                writer.write("Jane Doe,22,25000,Bad\n");
                writer.write("Bob Johnson,35,65000,Fair\n");
                writer.write("Alice Brown,19,12000,Bad\n");
                writer.write("Charlie Wilson,45,80000,Good\n");
                writer.write("Diana Davis,23,28000,Bad\n");
                writer.write("Edward Miller,30,55000,Good\n");
                writer.write("Fiona Garcia,21,150000,Fair\n");
                writer.write("George Martinez,40,95000,Good\n");
                writer.write("Helen Rodriguez,26,32000,Fair\n");
                writer.write("Ivan Lopez,18,8000,Bad\n");
                writer.write("Julia Anderson,33,48000,Good\n");
                writer.write("Kevin Taylor,24,22000,Bad\n");
                writer.write("Lisa Thomas,29,58000,Good\n");
                writer.write("Michael Jackson,20,200000,Bad\n");
                
                System.out.println("Sample CSV file created successfully!");
                
            } catch (IOException e) {
                System.err.println("Error creating sample CSV file: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}