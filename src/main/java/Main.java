public class Main {
    public static void main(String[] args) {
        // Delegate to the packaged Main class to avoid duplicate implementations
        org.example.Main.main(args);
    }
}