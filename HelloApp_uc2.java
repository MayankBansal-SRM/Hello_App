public class HelloApp_uc2 {
    public static void main(String[] args) {
        // Check if at least one command-line argument is provided
        if (args.length > 0) {
            // Access the first argument (index 0) and concatenate the string
            System.out.println("Hello, " + args[0] + "!");
        } else {
            // Fallback default value if no arguments are passed
            System.out.println("Hello, World!");
        }
    }
}