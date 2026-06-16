package lr13;

class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void speak() {
        System.out.println(name + " издает звук");
    }
}

class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println(name + " лает: Гав-гав!");
    }
}

class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    @Override
    public void speak() {
        System.out.println(name + " мяукает: Мяу!");
    }
}

public class Example1_Inheritance {
    public static void main(String[] args) {
        Animal animal = new Animal("Животное");
        Dog dog = new Dog("Шарик");
        Cat cat = new Cat("Мурзик");

        animal.speak();
        dog.speak();
        cat.speak();
    }
}
