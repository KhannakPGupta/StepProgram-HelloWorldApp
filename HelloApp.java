public class HelloApp {
    public static void main(String[] args) {
        // Variable to store the names to be greeted
        String names;

        // Check if command-line arguments were provided
        if (args.length > 0) {
            // Using String.join() method to efficiently concatenate multiple names with a specified delimiter
            names = String.join(", ", args);
        } else {
            // Use the default value "World" if no arguments are provided
            names = "World";
        }

        // Display the personalized greeting for all names
        System.out.println("Hello, " + names + "!");
    }
}
