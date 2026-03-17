public class HelloApp {
    public static void main(String[] args) {
        // Variable to store the names to be greeted
        String names;

        // Check if command-line arguments were provided
        if (args.length > 0) {
            // Join all names provided in args[] with a comma and space
            // String.join is an efficient way to combine multiple strings
            names = String.join(", ", args);
        } else {
            // Use the default value "World" if no arguments are provided
            names = "World";
        }

        // Display the personalized greeting for all names
        System.out.println("Hello, " + names + "!");
    }
}
