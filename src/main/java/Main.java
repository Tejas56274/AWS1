public class Main {
    public static void main(String[] args) {
        // Delegate to the packaged Main implementation to avoid code duplication
        org.example.Main.main(args);
    }
}