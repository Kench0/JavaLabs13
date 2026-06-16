package lr13;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("возраст должен быть от 0 до 150");
        }
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("имя: " + name + ", возраст: " + age);
    }
}

public class Example8_CustomException {
    public static void main(String[] args) {
        try {
            Person p1 = new Person("иван", 25);
            p1.display();

            Person p2 = new Person("петр", 200);
        } catch (InvalidAgeException e) {
            System.out.println("ошибка: " + e.getMessage());
        }
    }
}
