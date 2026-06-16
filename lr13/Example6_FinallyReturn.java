package lr13;

public class Example6_FinallyReturn {
    public static int testFinallyReturn() {
        try {
            System.out.println("в try");
            return 10;
        } finally {
            System.out.println("в finally");
            return 20;
        }
    }

    public static void main(String[] args) {
        int result = testFinallyReturn();
        System.out.println("результат: " + result);
    }
}
