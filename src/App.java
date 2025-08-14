import java.util.*;
import java.util.stream.Collectors;

/**
 * Main application class for the sample AI multi-language project.
 * This demonstrates basic Java functionality.
 */
public class App {
    private List<Double> numbers;
    
    // Constructor
    public App() {
        this.numbers = new ArrayList<>();
        System.out.println("Java App initialized!");
    }
    
    // Main method - entry point of the application
    public static void main(String[] args) {
        System.out.println("Hello from Java!");
        System.out.println("This is the App.java file in the multi-language project.");
        
        App app = new App();
        app.greet("Java Developer");
        app.demonstrateJavaFeatures();
    }
    
    /**
     * Greet a user with a personalized message
     * @param name The name to greet (default: "World")
     */
    public void greet(String name) {
        if (name == null || name.isEmpty()) {
            name = "World";
        }
        System.out.println("Hello, " + name + "! Welcome to the Java application.");
    }
    
    /**
     * Demonstrate various Java features
     */
    public void demonstrateJavaFeatures() {
        // Add some test numbers
        addNumbers(Arrays.asList(1.0, 2.0, 3.0, 4.0, 5.0));
        
        // Display the numbers
        displayNumbers();
        
        // Perform calculations
        System.out.println("Sum: " + calculateSum());
        System.out.println("Average: " + calculateAverage());
        System.out.println("Max: " + findMax());
        System.out.println("Min: " + findMin());
        System.out.println("Count: " + getCount());
        
        // Show squared values using streams
        List<Double> squared = getSquaredValues();
        System.out.println("Squared values: " + squared);
        
        // Demonstrate collections and streams
        demonstrateStreams();
        
        // Demonstrate object-oriented features
        demonstrateOOP();
    }
    
    /**
     * Add a single number to the collection
     * @param number The number to add
     */
    public void addNumber(double number) {
        numbers.add(number);
    }
    
    /**
     * Add multiple numbers to the collection
     * @param nums List of numbers to add
     */
    public void addNumbers(List<Double> nums) {
        numbers.addAll(nums);
    }
    
    /**
     * Calculate the sum of all numbers
     * @return The sum as a double
     */
    public double calculateSum() {
        return numbers.stream()
                     .mapToDouble(Double::doubleValue)
                     .sum();
    }
    
    /**
     * Calculate the average of all numbers
     * @return The average as a double
     */
    public double calculateAverage() {
        if (numbers.isEmpty()) return 0.0;
        return calculateSum() / numbers.size();
    }
    
    /**
     * Find the maximum value
     * @return The maximum value
     */
    public double findMax() {
        return numbers.stream()
                     .mapToDouble(Double::doubleValue)
                     .max()
                     .orElse(0.0);
    }
    
    /**
     * Find the minimum value
     * @return The minimum value
     */
    public double findMin() {
        return numbers.stream()
                     .mapToDouble(Double::doubleValue)
                     .min()
                     .orElse(0.0);
    }
    
    /**
     * Get the count of numbers
     * @return The count as an integer
     */
    public int getCount() {
        return numbers.size();
    }
    
    /**
     * Clear all numbers
     */
    public void clear() {
        numbers.clear();
    }
    
    /**
     * Display all numbers
     */
    public void displayNumbers() {
        System.out.println("Numbers: " + numbers);
    }
    
    /**
     * Get squared values of all numbers
     * @return List of squared values
     */
    public List<Double> getSquaredValues() {
        return numbers.stream()
                     .map(x -> x * x)
                     .collect(Collectors.toList());
    }
    
    /**
     * Demonstrate Java 8+ streams and functional programming
     */
    private void demonstrateStreams() {
        System.out.println("\n--- Demonstrating Java Streams ---");
        
        // Filter even numbers (treating doubles as integers for demo)
        List<Double> evenNumbers = numbers.stream()
                                         .filter(x -> x.intValue() % 2 == 0)
                                         .collect(Collectors.toList());
        System.out.println("Even numbers: " + evenNumbers);
        
        // Transform and collect
        List<String> numberStrings = numbers.stream()
                                           .map(x -> "Number: " + x)
                                           .collect(Collectors.toList());
        System.out.println("Formatted strings: " + numberStrings);
    }
    
    /**
     * Demonstrate object-oriented programming concepts
     */
    private void demonstrateOOP() {
        System.out.println("\n--- Demonstrating OOP Concepts ---");
        
        // Create a simple inner class
        MathOperation addition = new MathOperation() {
            @Override
            public double operate(double a, double b) {
                return a + b;
            }
        };
        
        System.out.println("Addition operation (3 + 4): " + addition.operate(3, 4));
        
        // Lambda expression (Java 8+)
        MathOperation multiplication = (a, b) -> a * b;
        System.out.println("Multiplication operation (3 * 4): " + multiplication.operate(3, 4));
    }
    
    /**
     * Functional interface for mathematical operations
     */
    @FunctionalInterface
    interface MathOperation {
        double operate(double a, double b);
    }
}
