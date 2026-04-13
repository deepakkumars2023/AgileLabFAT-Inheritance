class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void sound() {
        System.out.println("Dog is barking loudly");
    }
}

class Dog extends Animal {

    Dog(String name) {
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + " barks");
    }
}

public class App {
    public static void main(String[] args) {
        Dog d = new Dog("Tommy");
        d.sound();
    }
}