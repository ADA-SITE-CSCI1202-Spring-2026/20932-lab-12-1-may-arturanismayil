public class ThreadBugFix {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            System.out.println("Running in another thread");
        });

        // ===== Fix the bug =====
        t.start(); // Corrected from t.run() to t.start()

        System.out.println("Main finished");
    }
}