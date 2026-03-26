public class HelloApp {
    public static void main(String[] args) {
        // Variable to store the names to be greeted
        String names;

        // Check if command-line arguments were provided
        if (args.length > 0) {
            // Using StringBuilder for efficient string construction
            StringBuilder nameBuilder = new StringBuilder();
            
            // Using enhanced for-each loop to iterate through args[]
            for (String name : args) {
                // Append each name followed by a comma and space
                nameBuilder.append(name).append(", ");
            }
            
            // Remove the trailing comma and space using substring
            // nameBuilder.substring(0, nameBuilder.length() - 2)
            names = nameBuilder.substring(0, nameBuilder.length() - 2);
        } else {
            // Use the default value "World" if no arguments are provided
            names = "World";
        }

        // Display the personalized greeting for all names
        System.out.println("Hello, " + names + "!");
    }
}
