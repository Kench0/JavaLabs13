package lr13;

public class Example4_MultipleCatch {
    public static void main(String[] args) {
        try {
            System.out.println("0");
            throw new RuntimeException("ошибка");
        } catch (NullPointerException e) {
            System.out.println("1 NullPointerException");
        } catch (RuntimeException e) {
            System.out.println("2 RuntimeException");
        } catch (Exception e) {
            System.out.println("3 Exception");
        }
        System.out.println("4");
    }
}
