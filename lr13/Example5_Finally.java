package lr13;

public class Example5_Finally {
    public static int testFinally() {
        try {
            System.out.println("в try");
            return 1;
        } finally {
            System.out.println("в finally");
        }
    }

    public static void main(String[] args) {
        int result = testFinally();
        System.out.println("результат: " + result);
    }
}
