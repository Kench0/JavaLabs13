package lr13;

public class Example10_MultipleExceptions {
    public static void main(String[] args) {
        try {
            String str = null;
            System.out.println(str.length());
        } catch (NullPointerException e) {
            System.out.println("ошибка: null указатель");
        }

        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ошибка: индекс вне границ");
        }

        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ошибка: деление на ноль");
        }
    }
}
