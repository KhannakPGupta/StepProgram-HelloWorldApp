public class HelloApp {
    public static void main(String[] args) {
        // Variable to store the names to be greeted
        String names;

        // Check if command-line arguments were provided
        if (args.length > 0) {
            // Using StringBuilder for efficient string construction
            StringBuilder sb = new StringBuilder();
            
            // Using enhanced for-each loop to iterate through args[]
            for (String name : args) {
                // If sb is not empty, append a comma and space as delimiter
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(name);
            }
            names = sb.toString();
        } else {
            // Use the default value "World" if no arguments are provided
            names = "World";
        }

        // Display the personalized greeting for all names
        System.out.println("Hello, " + names + "!");
    }
}
