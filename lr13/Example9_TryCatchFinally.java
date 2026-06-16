package lr13;

public class Example9_TryCatchFinally {
    public static void processArray(int[] arr, int index) {
        try {
            System.out.println("доступ к элементу: " + arr[index]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ошибка: индекс вне границ");
        } finally {
            System.out.println("очистка ресурсов...");
        }
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3};

        System.out.println("попытка 1:");
        processArray(array, 1);

        System.out.println("попытка 2:");
        processArray(array, 10);
    }
}
