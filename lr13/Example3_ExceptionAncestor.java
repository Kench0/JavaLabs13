package lr13;

public class Example3_ExceptionAncestor {
    public static void main(String[] args) {
        try {
            System.out.println("0");
            throw new RuntimeException("непроверяемая ошибка");
        } catch (Exception e) {
            System.out.println("1 " + e);
        }
        System.out.println("2");
    }
}
