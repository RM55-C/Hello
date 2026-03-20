public class HelloUC3 {
    public static void main(String[] args) {
        // Default value
        String name = "World";

        // Check if argument is provided
        if (args.length > 0) {
            name = args[0];
        }

        System.out.println("Hello, " + name + "!");
    }
}