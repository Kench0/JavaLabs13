package lr13;

public class Example7_Throws {
    public static void divide(int x, int y) throws ArithmeticException {
        if (y == 0) {
            throw new ArithmeticException("деление на ноль!");
        }
        System.out.println("результат: " + (x / y));
    }

    public static void main(String[] args) {
        try {
            System.out.println("попытка 1:");
            divide(10, 2);

            System.out.println("попытка 2:");
            divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
