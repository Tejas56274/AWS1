public class Main {
    /**
     * Entry point that delegates to the packaged {@code org.example.Main} class.
     * This avoids duplicate implementation logic and keeps the behaviour consistent.
     */
    public static void main(String[] args) {
        org.example.Main.main(args);
    }
}
