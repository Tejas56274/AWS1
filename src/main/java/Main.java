public class Main {
    public static void main(String[] args) {
        // Delegate to the implementation in the proper package to avoid duplicate logic
        org.example.Main.main(args);
    }
}