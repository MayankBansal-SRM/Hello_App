public class HelloApp_uc3 {
    public static void main(String[] args) {
        // Use a ternary operator to check if an argument exists and assign the name
        String name = (args.length > 0) ? args[0] : "World";
        
        // Output the final concatenated string
        System.out.println("Hello, " + name + "!");
    }
}