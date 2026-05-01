interface NumberChecker {
    boolean check(int number);
    void printResult();
}

public class FixLambdaInterface {
    public static void main(String[] args) {
        NumberChecker isEven = new NumberChecker() {
            @Override
            public boolean check(int number) {
                return number % 2 == 0;
            }

            @Override
            public void printResult() {
                System.out.println("Even number check completed.");
            }
        };

        System.out.println(isEven.check(10)); // Output: true
        isEven.printResult();
    }
}