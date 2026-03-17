public class HelloApp {
    public static void main(String[] args) {
        // Use a ternary operator to check if a command-line argument is provided
        // If args.length > 0, assign args[0] to name; otherwise, default to "World"
        String name = (args.length > 0) ? args[0] : "World";
        
        // Print the personalized greeting
        System.out.println("Hello, " + name + "!");
    }
}
