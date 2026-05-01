public class LambdaThreadExample {
    public static void main(String[] args) {
        // ===== TODO 1 =====
        // Create a thread using lambda.
        Runnable task = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
            }
        };

        // ===== TODO 2 =====
        // Start the thread.
        Thread thread = new Thread(task);
        thread.start();

        System.out.println("Main method finished.");
    }
}